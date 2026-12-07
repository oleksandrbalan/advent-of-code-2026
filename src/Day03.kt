fun main() {
    val input = readInput("Day03")

    val data = Day03.parse(input)
    println(Day03.part1(data))
    println(Day03.part2(data))
}

private object Day03 {

    class Plan(
        private val raw: List<List<Boolean>>,
    ) {
        val size: Int = raw.size

        fun hasTree(row: Int, column: Int): Boolean {
            if (row !in 0 until size) return false
            if (column !in 0 until size) return false
            return raw[row][column]
        }

        fun forEachPosition(block: (row: Int, column: Int, value: Boolean) -> Unit) {
            repeat(size) { r ->
                repeat(size) { c ->
                    block(r, c, hasTree(r, c))
                }
            }
        }

        fun hasSquare(row: Int, column: Int, size: Int): Boolean {
            if (!hasTree(row + size, column + size)) {
                return false
            }
            if (!hasTree(row, column + size)) {
                return false
            }
            if (!hasTree(row + size, column)) {
                return false
            }
            return true
        }

        fun hasRotatedSquare(row: Int, column: Int, size: Int, diff: Int): Boolean {
            // bottom-right
            if (!hasTree(row + size, column + size - diff * 2)) {
                return false
            }

            // top-right
            if (!hasTree(row + diff, column + size - diff)) {
                return false
            }

            // bottom-left
            if (!hasTree(row + size - diff, column - diff)) {
                return false
            }
            return true
        }
    }

    fun parse(input: List<String>): Plan =
        Plan(
            input.map { line ->
                line.map { char ->
                    char == '#'
                }
            }
        )

    fun part1(plan: Plan): Int {
        var count = 0
        plan.forEachPosition { row, column, hasTree ->
            if (hasTree) {
                repeat(plan.size - 1) { size ->
                    if (plan.hasSquare(row, column, size + 1)) {
                        count += 1
                    }
                }
            }
        }
        return count
    }

    fun part2(plan: Plan): Int {
        var count = 0
        plan.forEachPosition { row, column, hasTree ->
            if (hasTree) {
                repeat(plan.size - 1) { size ->
                    repeat(size + 1) { diff ->
                        if (plan.hasRotatedSquare(row, column, size + 1, diff)) {
                            count += 1
                        }
                    }
                }
            }
        }
        return count
    }
}
