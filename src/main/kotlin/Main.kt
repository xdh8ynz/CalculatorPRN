import dev.forkhandles.result4k.valueOrNull

fun main() {
    val calculator = CalculatorRPN()

    val result = calculator.calculate("5 + 2").valueOrNull()
}
