fun main() {
    fun part1(input: List<String>): Int {
        val waypoint = "roygbv"
        var i = 0

        return input.first()
            .sumOf { letter ->
                val target: Int = waypoint.indexOf(char = letter)
                val steps: Int = (target - i).mod(other = waypoint.length)
                    .let { if (it == 0) waypoint.length else it }

                i = target
                steps
            }
    }

    fun part2(input: List<String>): Int {
        val map: Map<Char, Int> = mapOf(
            'r' to 6,
            'v' to 5,
            'b' to 4,
            'g' to 3,
            'y' to 2,
            'o' to 1,
        )

        val sorted: String = input.first()
            .toCharArray()
            .sortedByDescending { char -> map[char] }
            .joinToString(separator = "")

        return part1(input = listOf(sorted))
    }

    val testInput = readInput("Day02_test")
    //check(part1(testInput) == 16)
    check(part2(testInput) == 32)

    val input = readInput("Day02")
    //part1(input).println()
    part2(input).println()
}