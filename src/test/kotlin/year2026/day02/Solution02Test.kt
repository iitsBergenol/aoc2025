package year2026.day02

import de.bergenholtz.year2025.day01.Solution01
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class Solution02Test {

    @Test
    fun testWay() {

        val s = Solution02()

        s.stepsToNext('r', 'r') shouldBe 6

    }

    @Test
    fun testWay2() {

        val s = Solution02()

        s.solveFirst(listOf("oygbv")) shouldBe 11
        s.solveFirst(listOf("vbgyor")) shouldBe 30
        s.solveFirst(listOf("vvvvvv")) shouldBe 35
    }

}