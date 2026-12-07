fun main() {
    val input = readInput("Day04")

    println(Day04.part1(input))
    println(Day04.part2(input))
}

private object Day04 {

    fun part1(barcodes: List<String>): Int =
        barcodes.sumOf { barcode ->
            for (step in 1 until barcode.length) {
                val match = List(step) { it }.all { index ->
                    hasSameCharOnIndex(barcode, index, step)
                }

                if (match) {
                    return@sumOf step
                }
            }
            return@sumOf barcode.length
        }

    fun part2(barcodes: List<String>): Int {
        return part1(
            listOf(
                barcodes.joinToString(separator = "")
            )
        )
    }

    fun hasSameCharOnIndex(barcode: String, index: Int, step: Int): Boolean {
        var char: Char? = null
        for (i in index until barcode.length step step) {
            val current = barcode[i].takeIf { it != '?' }
            if (char != null && current != null && char != current) {
                return false
            }
            if (char == null) {
                char = current
            }
        }
        return true
    }
}
