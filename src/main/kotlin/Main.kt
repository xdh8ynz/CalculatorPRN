import dev.forkhandles.result4k.valueOrNull

fun main() {
    val calculator = CalculatorRPN()

    val result = calculator.calculate("7 + 2^3 -(2 * (3 - 4))").valueOrNull()
}
