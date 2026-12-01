package year2026.day01

class Solution2026Day01 {

    fun solveFirst(input: List<String>, output: Boolean = false): Int {

        val max = input.groupBy { it }
        .map { it.key to it.value.size }
            .sortedByDescending { (key, count) ->   count }


        val value = max.take(3).map { it.first.toInt() }.fold(1) { acc, value -> acc * value }


        println(max)
        println(value)

        return value
    }

    fun solveSecond(input: List<String>, output: Boolean = false): Int {

        val max = input.groupBy { it }
            .map { it.key to it.value.size }
            .sortedBy { (key, count) ->   count }


        val value = max.take(3).map { it.first.toInt() }.fold(1) { acc, value -> acc * value }


        println(max)
        println(value)

        return value
    }



}