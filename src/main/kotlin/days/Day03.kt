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
            val grid = input.map { it.map { c -> if (c == '#') true else false } }
            var solution1: Number
            var solution2: Number
            val time1 = measureTimeMillis {
                solution1 = part1(grid)
            }
            val time2 = measureTimeMillis {
                solution2 = part2(grid)
            }

            solutions.add(Solution(this.javaClass.simpleName, fileName, solution1, time1,solution2, time2))
        }

        return solutions
    }

    private fun part1(grid: List<List<Boolean>>): Int {
        var count = 0

        for (row in 0 until grid.size-1) {
            for (column in 0 until grid[row].size-1) {
                if (grid[row][column]) {
                    for (i in 1 until grid[row].size - column) {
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
        if (x < 0 || y < 0 || this.lastIndex < x || this[x].lastIndex < y ) {
            return false
        }

        return this[x][y]
    }

    private fun part2(grid: List<List<Boolean>>): Int {
        var count = 0

        for (row in 0 until grid.size-1) {
            for (column in 0 until grid[row].size-1) {
                if (grid[row][column]) {
                    for (x in 0 until grid[row].size-row) {
                        for (y in 1 until grid.size-column) {
                            if (grid[row + x][column+y]) {
                                // check if there's a tree to the bottom left and below
                                if (grid.hasTree(row + y, column - x) && grid.hasTree(row + y + x, column - x + y ))
                                    count ++
                            }
                        }
                    }
                }
            }
        }

        return count
    }
}