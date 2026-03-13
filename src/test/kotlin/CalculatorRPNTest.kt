import dev.forkhandles.result4k.valueOrNull
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.assertEquals

class CalculatorRPNTest {
    val calculator = CalculatorRPN()

    @Test
    fun testAddition() {
        assertEquals(4.0, calculator.calculate("2 + 2").valueOrNull())
    }

    @Test
    fun testSubtraction() {
        assertEquals(3.0, calculator.calculate("5 - 2").valueOrNull())
    }

    @Test
    fun testMultiplication() {
        assertEquals(40.0, calculator.calculate("5 * 8").valueOrNull())
    }

    @Test
    fun testDivide() {
        assertEquals(2.5, calculator.calculate("5 / 2").valueOrNull())
    }

    @Test
    fun testUnaryMinus() {
        assertEquals(-40.0, calculator.calculate("-8 * (2 + 3)").valueOrNull())
    }

    @Test
    fun testPower() {
        assertEquals(16.0, calculator.calculate("4^2").valueOrNull())
    }

    @ParameterizedTest
    @CsvSource(
        "-(1 + 2), -3.0",
        "5 - (2 * 3) + 8, 7.0",
        "7 + 2^3 -(2 * (3 - 4)), 17.0",
        "2 * 3 + 5, 11.0",
    )
    fun testCorrectExpressions(
        expression: String,
        result: Double,
    ) {
        assertEquals(result, calculator.calculate(expression).valueOrNull())
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "(())",
            ") + 2",
            "2 + 2 ( 2 + 2)",
            "2 @ 2 + 2",
            "-1 + 2 * + 2",
        ],
    )
    fun testIncorrectExpressions(expression: String) {
        assertEquals(null, calculator.calculate(expression).valueOrNull())
    }
}
