package data

data class OpenBracketToken(
    val symbol: String,
) : Token {
    companion object {
        fun isOpenBracketToken(symbol: String): Boolean = symbol == "("
    }
}
