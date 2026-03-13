package data

data class OperationToken(
    val symbol: String,
) : Token {
    companion object {
        val operationsAvailable =
            listOf(
                Operation("+", 1),
                Operation("-", 1),
                Operation("*", 2),
                Operation("/", 2),
                Operation("^", 3),
            )

        fun getMaxPrecedence(): Int = operationsAvailable.maxOfOrNull { it.precedence } ?: 0

        fun getPrecedence(symbol: String): Int = operationsAvailable.find { it.symbol == symbol }?.precedence ?: 0

        fun isOperationToken(symbol: String): Boolean = operationsAvailable.map { it.symbol }.contains(symbol)
    }
}
