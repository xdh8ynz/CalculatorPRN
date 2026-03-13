import dev.forkhandles.result4k.valueOrNull

// TODO: добавить .gitignore

fun main() {
    val calculator = Calculator()

    val rpn = calculator.infixToRPN("(-1 + 2)/4 * -3").valueOrNull()
    println("RPN")
    println(rpn)

    if (rpn != null) {
        val result = calculator.calculate(rpn).valueOrNull()

        println("result")
        println(result)
    }
}
