fun main() {
    fun part1(input: List<String>): String {
        val seed: String = input[0].substringAfter(delimiter = "Seed:")
            .trim()
        val start: Int = input[1].substringAfter(delimiter = "Password start:")
            .trim()
            .toInt()
        val length: Int = input[2].substringAfter(delimiter = "Password length:")
            .trim()
            .toInt()

        var n = 0
        var password = seed

        while (password.length < start + length) {
            password += password.substring(startIndex = n, endIndex = 2*n + 1)
                .reversed()
            n++
        }

        return password.substring(
            startIndex = start - 1,
            endIndex = start + length - 1
        )
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    val testInput = readInput("Day08_test")
    check(part1(testInput) == "dceacbed")
    //check(part2(testInput) == "edebcaac")


    val input = readInput("Day08")
    part1(input).println()
    //part2(input).println()
}