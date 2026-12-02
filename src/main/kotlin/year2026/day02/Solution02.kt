package year2026.day02

class Solution02 {
    val pattern = "roygbv"

    fun solveFirst(input: List<String>, output: Boolean = false): Int {
        val way = input.first()

        var length = 0;
        val currentWaypoint = 'r'
        way.forEach { nextChar ->
            length += stepsToNext(currentWaypoint, nextChar)
        }

        return length

    }

    fun stepsToNext(start: Char, target: Char): Int {
        val startInt = pattern.indexOf(start)
        val targetInt = pattern.indexOf(target)

        return if (startInt < targetInt) {
            targetInt - startInt
        } else {
            pattern.length - targetInt + startInt
        }
    }
}