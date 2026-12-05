package days

import Solution
import multiply
import readInputAsLines
import kotlin.system.measureTimeMillis

class Day01 : Day {
    override fun runDay(): List<Solution> {
        // TODO: Change used input files
        val fileNames = listOf("day01_example.txt", "day01.txt")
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

    private fun part1(input: List<String>): Long {
        val x = input.map { it.toInt() }.groupingBy { it }
            .eachCount().entries.stream()
            .sorted { a, b -> b.value.compareTo(a.value) }
            .limit(3)
            .flatMap { mp -> java.util.stream.Stream.of(mp.key) }
            .collect(java.util.stream.Collectors.toList())
        return multiply(x as List<Int>)
    }

    private fun part2(input: List<String>): Long {
        val x = input.map { it.toInt() }.groupingBy { it }
            .eachCount().entries.stream()
            .sorted { a, b -> a.value.compareTo(b.value) }
            .limit(3)
            .flatMap { mp -> java.util.stream.Stream.of(mp.key) }
            .collect(java.util.stream.Collectors.toList())
        return multiply(x as List<Int>)
    }
}