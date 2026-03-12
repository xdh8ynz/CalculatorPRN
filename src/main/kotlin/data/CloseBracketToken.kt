package data

data class CloseBracketToken(
    val symbol: String,
) : Token {
    companion object {
        fun isCloseBracketToken(symbol: String): Boolean = symbol == ")"
    }
}
