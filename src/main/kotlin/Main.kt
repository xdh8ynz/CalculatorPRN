import dev.forkhandles.result4k.valueOrNull

fun main() {
    val calculator = CalculatorRPN()

    val result = calculator.calculate("2 + 3 ) )").valueOrNull()
}
