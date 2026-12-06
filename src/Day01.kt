fun main() {
    val input = readInput("Day01")

    val parsed = Day01.parse(input)
    val data = Day01.process(parsed)
    println(Day01.part1(data))
    println(Day01.part2(data))
}

private object Day01 {

    fun parse(input: List<String>): List<Int> =
        input.map { it.toInt() }

    fun process(numbers: List<Int>): List<Int> =
        numbers.sortedByFrequency()

    fun part1(numbers: List<Int>): Int {
        return numbers
            .takeLast(3)
            .multiply()
    }

    fun part2(numbers: List<Int>): Int {
        return numbers
            .take(3)
            .multiply()
    }

    private fun List<Int>.sortedByFrequency(): List<Int> {
        val map = mutableMapOf<Int, Int>().withDefault { 0 }
        forEach {
            map[it] = map.getValue(it) + 1
        }
        return map.entries
            .sortedBy { it.value }
            .map { it.key }
    }

    private fun List<Int>.multiply(): Int =
        fold(1) { acc, i -> acc * i }
}
