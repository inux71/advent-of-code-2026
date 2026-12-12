fun main() {
    fun part1(input: List<String>): Long {
        var acc = 2026L

        for (line in input.map { l -> l.substringAfter(delimiter = "acc =").trim() }) {
            if (line.contains(other = "if")) {
                val condition: String = line.substringAfter(delimiter = "if")
                    .trim()
                val lowerThan: Boolean = condition.contains(char = '<')
                val number: Long = if (lowerThan) {
                    condition.substringAfter(delimiter = '<')
                        .trim()
                        .toLong()
                } else {
                    condition.substringAfter(delimiter = '>')
                        .trim()
                        .toLong()
                }

                when (lowerThan) {
                    true -> {
                        if (acc >= number) {
                            continue
                        }
                    }
                    false -> {
                        if (acc <= number) {
                            continue
                        }
                    }
                }
            }

            when (line.contains(other = "acc +")) {
                true -> {
                    val number: Long = if (line.contains(other = "if")) {
                        line.substringAfter(delimiter = "acc +")
                            .substringBefore(delimiter = "if")
                            .trim()
                            .toLong()
                    } else {
                        line.substringAfter(delimiter = "acc +")
                            .trim()
                            .toLong()
                    }

                    acc += number
                }
                false -> {
                    val number: Long = line.substringBefore(delimiter = "- acc")
                        .trim()
                        .toLong()

                    acc = number - acc
                }
            }
        }

        return acc
    }

    fun part2(input: List<String>): Int {
        // DON'T UNDERSTAND THIS PART
        return input.size
    }

    val testInput = readInput("Day11_test")
    check(part1(testInput) == 3545L)
    //check(part2(testInput) == 193050)

    val input = readInput("Day11")
    part1(input).println()
    //part2(input).println()
}