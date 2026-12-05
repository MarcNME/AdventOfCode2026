package days

import Solution
import readInputAsLines
import kotlin.system.measureTimeMillis

class Day03 : Day {
    override fun runDay(): List<Solution> {
        // TODO: Change used input files
        val fileNames = listOf("day03_example.txt", "day03.txt")
        val solutions = mutableListOf<Solution>()
        for (fileName in fileNames) {
            val input = readInputAsLines(fileName)

            var solution1: Number
            var solution2: Number
            val time1 = measureTimeMillis {
                solution1 = part1(input)
            }
            val time2 = measureTimeMillis {
                solution2 = part2(input)
            }

            solutions.add(Solution(this.javaClass.simpleName, fileName, solution1, time1,solution2, time2))
        }

        return solutions
    }

    private fun part1(input: List<String>): Int {
        val grid = input.map { it.map { c -> if (c == '#') true else false } }

        grid.printField()
        var count = 0

        grid.forEachIndexed { row, line ->
            line.forEachIndexed { column, field ->
                if (field) {
                    for (i in 1 until grid.size - column) {
                        if (grid[row][column + i]) {
                            if (grid.hasTree(row + i, column) && grid.hasTree(row + i, column + i)) {
                                count++
                            }
                        }
                    }
                }
            }
        }

        return count
    }

    private fun List<List<Boolean>>.hasTree(x: Int, y: Int): Boolean {
        if (this.lastIndex < x || this[x].lastIndex < y) {
            return false
        }

        return this[x][y]
    }

    private fun part2(input: List<String>): Int {
        return 0
    }

    private fun List<List<Boolean>>.printField() {
        forEach { line ->
            line.forEach { field ->
                if (field) {
                    print('#')
                } else
                    print('.')
            }
            println()
        }
    }
}