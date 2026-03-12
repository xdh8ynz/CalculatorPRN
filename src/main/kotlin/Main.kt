import dev.forkhandles.result4k.valueOrNull

// TODO: добавить .gitignore

fun main() {
    val tokens = Calculator.splitIntoTokens("-1 + -2 - 3").valueOrNull() ?: listOf()

    for (token in tokens) {
        println(token)
    }
}
