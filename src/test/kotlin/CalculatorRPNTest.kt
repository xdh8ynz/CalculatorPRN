import dev.forkhandles.result4k.valueOrNull
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class CalculatorRPNTest {
    val calculator = CalculatorRPN()

    @Test
    fun testAddition() {
        assertEquals(calculator.calculate("2 + 2").valueOrNull(), 4.0)
    }
}
