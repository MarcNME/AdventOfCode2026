package days

import Solution
import readInputAsLines
import readInputAsString
import java.util.stream.IntStream.range
import kotlin.system.measureTimeMillis

class Day02 : Day {
    override fun runDay(): List<Solution> {
        // TODO: Change used input files
        val fileNames = listOf("day02_example.txt", "day02.txt")
        val solutions = mutableListOf<Solution>()
        for (fileName in fileNames) {
            val input = readInputAsString(fileName).removeSuffix("\n")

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

    private val pattern = "roygbv"


    private fun part1(input: String): Int {
        var sum = 0
        var current = 'r'
        for (c in input) {
            var steps = pattern.indexOf(c) - pattern.indexOf(current)
            if (steps < 1) steps += 6

            current = c
            sum += steps
        }
        return sum
    }

    val sorting = "rvbgyo"

    private fun part2(input: String): Int {
        var sum = 0
        var current = 'r'

        val sortedInput = input.toCharArray().sortedBy { sorting.indexOf(it) }

        return part1(sortedInput.joinToString(separator = ""))
    }
}