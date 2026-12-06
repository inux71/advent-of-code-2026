fun main() {
    fun bfs(
        start: Int,
        lights: Map<Int, Set<Int>>
    ): Map<Int, Int> {
        val distances: MutableMap<Int, Int> = mutableMapOf(start to 0)
        val queue: ArrayDeque<Int> = ArrayDeque()

        queue.add(element = start)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()

            lights[current].orEmpty()
                .forEach { neighbour ->
                    if (neighbour !in distances) {
                        distances[neighbour] = distances[current]!! + 1

                        queue.add(neighbour)
                    }
                }
        }

        return distances
    }

    fun part1(input: List<String>): Int {
        val lights: MutableMap<Int, MutableSet<Int>> = mutableMapOf()

        input.forEach { line ->
            val key: Int = line.substringBefore(delimiter = "-")
                .toInt()
            val values: List<Int> = line.substringAfter(delimiter = "-")
                .split(",")
                .map { it.toInt() }

            values.forEach { value ->
                lights.getOrPut(key = key) { mutableSetOf() }.add(element = value)
                lights.getOrPut(key = value) { mutableSetOf() }.add(element = key)
            }
        }

        return lights.keys.minBy { vertex ->
            bfs(
                start = vertex,
                lights = lights
            ).values.max()
        }
    }

    fun part2(
        input: List<String>,
        knownCoordinates: Map<Int, Set<Int>>,
        lightId: Int
    ): Set<Int> {
        val lights: MutableMap<Int, MutableSet<Int>> = mutableMapOf()

        input.forEach { line ->
            val key: Int = line.substringBefore(delimiter = "-")
                .toInt()
            val values: List<Int> = line.substringAfter(delimiter = "-")
                .split(",")
                .map { it.toInt() }

            values.forEach { value ->
                lights.getOrPut(key = key) { mutableSetOf() }.add(element = value)
                lights.getOrPut(key = value) { mutableSetOf() }.add(element = key)
            }
        }

        val coordinates: MutableMap<Int, Set<Int>> = mutableMapOf()

        knownCoordinates.forEach { (key, value) ->
            coordinates[key] = value
        }

        return coordinates[lightId]!!
    }

    val testInput = readInput("Day06_test")
    //check(part1(testInput) == 6)
    check(part2(
        input = testInput,
        knownCoordinates = mapOf(
            1 to setOf(11, 20),
            2 to setOf(10, 22),
            3 to setOf(12, 20),
        ),
        lightId = 7
    ) == setOf(12, 22))

    val input = readInput("Day06")
    //part1(input).println()
    part2(
        input = input,
        knownCoordinates = mapOf(
            1 to setOf(47, 30),
            2 to setOf(29, 59),
            3 to setOf(56, 35),
        ),
        lightId = 2026
    ).println()
}