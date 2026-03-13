import data.ErrorMessage
import dev.forkhandles.result4k.Result4k

interface Calculator {
    fun calculate(expression: String): Result4k<Double, ErrorMessage>
}
