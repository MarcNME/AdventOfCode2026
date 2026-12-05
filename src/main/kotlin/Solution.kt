import de.m3y.kformat.Table
import de.m3y.kformat.table

class Solution(
    val day: String,
    val inputFile: String,
    val solutionPart1: Number,
    val timePart1: Long,
    val solutionPart2: Number,
    val timePart2: Long
)

fun List<Solution>.toTable(): String =
    table {
        header("Day", "Input File", "Part 1", "Time Part 1 (ms)", "Part 2", "Time Part 2 (ms)")
        forEach { solution ->
            row(
                solution.day,
                solution.inputFile,
                solution.solutionPart1,
                solution.timePart1,
                solution.solutionPart2,
                solution.timePart2
            )
        }
        hints {
            borderStyle = Table.BorderStyle.SINGLE_LINE
            alignment("Input File", Table.Hints.Alignment.LEFT)
            alignment("Part 1", Table.Hints.Alignment.RIGHT)
            alignment("Time Part 1 (ms)", Table.Hints.Alignment.LEFT)
            alignment("Part 2", Table.Hints.Alignment.RIGHT)
            alignment("Time Part 2 (ms)", Table.Hints.Alignment.LEFT)
        }
    }.render().toString()