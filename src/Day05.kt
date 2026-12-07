fun main() {
    val input = readInput("Day05")

    val data = Day05.parse(input)
    println(Day05.part1(data))
    println(Day05.part2(data))
}

private object Day05 {

    class FancyMicrowave(initialValue: Int = 0) {
        var value: Int = initialValue
            private set

        fun enter(instruction: Instruction, cap: Boolean = false): FancyMicrowave {
            val newValue = when (instruction) {
                is Instruction.Append -> {
                    if (value == 0) {
                        instruction.value
                    } else {
                        value * 10 + instruction.value
                    }
                }

                is Instruction.Multiply -> {
                    value * instruction.value
                }

                is Instruction.Divide -> {
                    value / instruction.value
                }

                is Instruction.Replace -> {
                    value.toString().map {
                        if (it.digitToInt() == instruction.from) {
                            instruction.to.digitToChar()
                        } else {
                            it
                        }
                    }.joinToString(separator = "").toInt()
                }

                is Instruction.Octal -> {
                    value.toString(8).toInt()
                }

                is Instruction.Backspace -> {
                    value / 10
                }
            }

            if (cap && newValue > 9999) {
                return this
            }

            value = newValue
            return this
        }

        sealed interface Instruction {
            data class Append(val value: Int) : Instruction
            data class Multiply(val value: Int) : Instruction
            data class Divide(val value: Int) : Instruction
            data class Replace(val from: Int, val to: Int) : Instruction
            data object Octal : Instruction
            data object Backspace : Instruction
        }
    }

    fun parse(input: List<String>): Set<FancyMicrowave.Instruction> {
        val line = input.first()
        return line.split(" ").map { instruction ->
            when {
                instruction == "[bksp]" -> FancyMicrowave.Instruction.Backspace
                instruction == "[oct]" -> FancyMicrowave.Instruction.Octal
                instruction.contains("->") -> run {
                    val values = instruction
                        .split("->")
                        .map { it.trim('[', ']').toInt() }
                    FancyMicrowave.Instruction.Replace(
                        from = values.first(),
                        to = values.last(),
                    )
                }

                instruction.contains("/") -> FancyMicrowave.Instruction.Divide(
                    value = instruction.trim('[', ']').trim('/').toInt()
                )

                instruction.contains("*") -> FancyMicrowave.Instruction.Multiply(
                    value = instruction.trim('[', ']').trim('*').toInt()
                )

                else -> FancyMicrowave.Instruction.Append(
                    value = instruction.trim('[', ']').toInt()
                )
            }
        }.toSet()
    }

    fun part1(instructions: Set<FancyMicrowave.Instruction>): Int {
        val combinations = generateCombinations(3, instructions)
        return combinations.map { instructions ->
            FancyMicrowave(0).let {
                instructions.forEach(it::enter)
                it.value
            }
        }.toSet().sum()
    }

    fun part2(instructions: Set<FancyMicrowave.Instruction>): Int {
        val visited = mutableSetOf<Int>()

        val pending = ArrayDeque<Int>()
        pending.add(0)

        while (pending.isNotEmpty()) {
            val value = pending.removeFirst()
            visited.add(value)

            instructions.forEach {
                val microwave = FancyMicrowave(value)
                    .enter(it, true)
                if (microwave.value !in visited) {
                    pending.add(microwave.value)
                }
            }
        }
        return visited.sum()
    }

    private fun generateCombinations(
        maxSize: Int,
        instructions: Set<FancyMicrowave.Instruction>,
    ): Sequence<List<FancyMicrowave.Instruction>> = sequence {
        if (maxSize == 1) {
            instructions.forEach {
                yield(listOf(it))
            }
        } else {
            instructions.forEach { instruction ->
                yieldAll(
                    generateCombinations(
                        maxSize = maxSize - 1,
                        instructions = instructions,
                    ).map {
                        it + instruction
                    }
                )
            }
        }
    }
}
