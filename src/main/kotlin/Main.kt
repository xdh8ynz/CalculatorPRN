import dev.forkhandles.result4k.valueOrNull

// TODO: добавить .gitignore

fun main() {
    val calculator = CalculatorRPN()

    val result = calculator.calculate("(-1 + 2)/4 * -3").valueOrNull()
    println(result)
}
