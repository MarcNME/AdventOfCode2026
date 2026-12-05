package days

import Solution
import readInputAsLines
import kotlin.system.measureTimeMillis

//TODO: Change class name
class Day00 : Day {
    override fun runDay(): List<Solution> {
        // TODO: Change used input files
        val fileNames = listOf("day00_example.txt", "day00.txt")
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

            solutions.add(Solution(this.javaClass.simpleName, fileName, solution1, time1, solution2, time2))
        }

        return solutions
    }

    private fun part1(input: List<String>): Int {
        TODO("Template for part1")
    }

    private fun part2(input: List<String>): Int {
        TODO("Template for part2")
    }
}