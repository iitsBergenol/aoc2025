package year2026.day02

class Solution02 {
    val pattern= "roygbv"

    fun solveFirst(input: List<String>, output: Boolean = false): Int {
        val way = input.first()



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