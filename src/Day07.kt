fun main() {
    fun getCoordinates(
        location: String,
        locations: Map<String, String>
    ): Pair<Int, Int> {
        val coordinates: String = locations[location]!!

        if (coordinates.startsWith(prefix = "is at")) {
            val c: List<Int> = coordinates.substringAfter(delimiter = "is at")
                .trim()
                .split(",")
                .map { it.toInt() }

            return c[0] to c[1]
        }

        if (coordinates.startsWith(prefix = "is between")) {
            val ls: List<String> = coordinates.substringAfter(delimiter = "is between")
                .split("and")
                .map { it.trim() }

            val firstCoordinates: Pair<Int, Int> = getCoordinates(
                location = ls.first(),
                locations = locations
            )

            val secondCoordinates: Pair<Int, Int> = getCoordinates(
                location = ls.last(),
                locations = locations
            )

            return (firstCoordinates.first + secondCoordinates.first) / 2 to (firstCoordinates.second + secondCoordinates.second) / 2
        }

        // is ... from ...
        val distance: List<Int> = coordinates.substringAfter(delimiter = "is")
            .substringBefore(delimiter = "from")
            .trim()
            .split(",")
            .map { it.toInt() }
        val l: String = coordinates.substringAfter(delimiter = "from")
            .trim()
        val c: Pair<Int, Int> = getCoordinates(
            location = l,
            locations = locations
        )

        return (c.first + distance.first()) to (c.second + distance.last())
    }

    fun part1(
        input: List<String>,
        location: String
    ): Pair<Int, Int> {
        val locations: MutableMap<String, String> = mutableMapOf()

        input.forEach { line ->
            val key: String = line.substringBefore(delimiter = "is")
                .trim()
            val value = line.substringAfter(delimiter = key)
                .trim()

            locations[key] = value
        }

        return getCoordinates(
            location = location,
            locations = locations
        )
    }

    val testInput = readInput("Day07_test")
    check(part1(input = testInput, location = "SHOVEL") == Pair(10185, 13797))
    //check(part2(testInput) == 193050)

    val input = readInput("Day07")
    part1(input = input, location = "SHOVEL").println()

    // DOESN'T WORK
    //part1(input = input, location = "X").println()
}