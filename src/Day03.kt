fun main() {
    fun part1(input: List<String>): Int {
        val width = input.first()
            .length
        val height = input.size

        return input.withIndex().sumOf { (y, line) ->
            line.indices.sumOf { x ->
                if (line[x] != '#') return@sumOf 0

                (1 until minOf(width - x, height - y)).count { i ->
                    input[y][x + i] == '#' &&
                    input[y + i][x] == '#' &&
                    input[y + i][x + i] == '#'
                }
            }
        }
    }

    fun part2(input: List<String>): Int {
        val width = input.first()
            .length
        val height = input.size

        return input.withIndex().sumOf { (y, line) ->
            line.indices.sumOf { x ->
                if (line[x] != '#') return@sumOf 0

                (-height until height).sumOf { dy ->
                    (-width until width).count { dx ->
                        if (dx == 0 && dy == 0) return@count false

                        val x2 = x - dy
                        val y2 = y + dx

                        val x3 = x + dx
                        val y3 = y + dy

                        val x4 = x + dx - dy
                        val y4 = y + dy + dx

                        x2 in 0 until width && y2 in 0 until height &&
                        x3 in 0 until width && y3 in 0 until height &&
                        x4 in 0 until width && y4 in 0 until height &&
                        input[y2][x2] == '#' &&
                        input[y3][x3] == '#' &&
                        input[y4][x4] == '#'
                    }
                }
            }
        } / 4
    }

    val testInput = readInput("Day03_test")
    //check(part1(testInput) == 1)
    check(part2(testInput) == 1)

    val input = readInput("Day03")
    //part1(input).println()
    part2(input).println()
}