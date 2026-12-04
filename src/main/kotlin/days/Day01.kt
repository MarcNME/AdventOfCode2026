package days

import Solution
import multiply
import readInputAsLines

class Day01 : Day {
    override fun runDay(): List<Solution> {
        // TODO: Change used input files
        val fileNames = listOf("day01_example.txt", "day01.txt")
        val solutions = mutableListOf<Solution>()
        for (fileName in fileNames) {
            val input = readInputAsLines(fileName)
            solutions.add(Solution(this.javaClass.simpleName, fileName, part1(input), part2(input)))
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