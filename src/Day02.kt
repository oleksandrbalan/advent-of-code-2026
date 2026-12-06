fun main() {
    val input = readInput("Day02")

    val data = Day02.parse(input)
    println(Day02.part1(data))
    println(Day02.part2(data))
}

private object Day02 {

    fun parse(input: List<String>): List<Int> =
        input[0].map {
            when (it) {
                'o' -> 1
                'y' -> 2
                'g' -> 3
                'b' -> 4
                'v' -> 5
                'r' -> 6
                else -> error("No mapping for '$it'")
            }
        }

    fun part1(instructions: List<Int>): Int {
        var totalDistance = 0
        var current = 6
        instructions.forEach { waypoint ->
            val distance = (waypoint - current).let { if (it <= 0) 6 + it else it }
            totalDistance += distance
            current = totalDistance % 6
        }
        return totalDistance
    }

    fun part2(instructions: List<Int>): Int {
        return part1(instructions.sortedDescending())
    }
}
