fun main() {
    fun isSizeAllowed(
        input: String,
        size: Int
    ): Boolean {
        return if (size < 0) true else input.length <= size
    }

    fun calculate(
        instructions: List<String>,
        width: Int = -1
    ): Int {
        var value = "0"

        for (instruction in instructions) {
            // [A]
            if (instruction.matches(regex = Regex("^\\[[0-9]+]$"))) {
                val next: Int = instruction.substringAfter(delimiter = "[")
                    .substringBefore(delimiter = "]")
                    .toInt()

                if (value == "0") {
                    value = next.toString()
                } else if (isSizeAllowed(input = (value + next), size = width)) {
                    value += next
                }

                continue
            }

            // [*A]
            if (instruction.matches(regex = Regex("^\\[\\*[0-9]+]$"))) {
                val next: Int = instruction.substringAfter(delimiter = "[*")
                    .substringBefore(delimiter = "]")
                    .toInt()

                if (isSizeAllowed(input = ((value.toInt() * next).toString()), size = width)) {
                    value = (value.toInt() * next).toString()
                }

                continue
            }

            // [/A]
            if (instruction.matches(regex = Regex("^\\[/[0-9]+]$"))) {
                val next: Int = instruction.substringAfter(delimiter = "[/")
                    .substringBefore(delimiter = "]")
                    .toInt()

                value = (value.toInt() / next).toString()

                continue
            }

            // [A->B]
            if (instruction.matches(regex = Regex("^\\[[0-9]+->[0-9]+]$"))) {
                val first: String = instruction.substringAfter(delimiter = "[")
                    .substringBefore(delimiter = "->")
                val second: String = instruction.substringAfter(delimiter = "->")
                    .substringBefore(delimiter = "]")

                value = value.replace(oldValue = first, newValue = second)

                continue
            }

            // [oct]
            if (instruction == "[oct]") {
                if (isSizeAllowed(input = (value.toInt().toString(radix = 8)), size = width)) {
                    value = value.toInt()
                        .toString(radix = 8)
                }

                continue
            }

            // [bksp]
            if (instruction == "[bksp]") {
                value = value.take(n = value.length - 1)

                if (value == "") {
                    value = "0"
                }

                continue
            }
        }

        return value.toInt()
    }

    fun calculateVariationsSum(
        input: List<String>,
        sums: MutableSet<Int>,
        n: Int
    ) {
        for (length in 1..n) {
            fun generate(current: MutableList<String>) {
                if (current.size == length) {
                    sums.add(calculate(instructions = current, width = n))

                    return
                }

                for (element in input) {
                    current.add(element)
                    generate(current)
                    current.removeAt(current.lastIndex)
                }
            }

            generate(current = mutableListOf())
        }
    }

    fun part1(input: List<String>): Int {
        val instructions: List<String> = input.first()
            .split(" ")
        val sums = mutableSetOf<Int>()

        calculateVariationsSum(
            input = instructions,
            sums = sums,
            n = 3
        )

        return sums.sum()
    }

    // IT DOESN'T WORK
    fun part2(input: List<String>): Int {
        val instructions: List<String> = input.first()
            .split(" ")
        val sums = mutableSetOf<Int>()

        calculateVariationsSum(
            input = instructions,
            sums = sums,
            n = instructions.size - 1
        )

        return sums.sum()
    }

    val testInput = readInput("Day05_test")
    //check(part1(testInput) == 4268)
    check(part2(testInput) == 35332647)

    val input = readInput("Day05")
    //part1(input).println()
    //part2(input).println()
}