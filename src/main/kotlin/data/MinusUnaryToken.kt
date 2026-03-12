package data

data class MinusUnaryToken(
    val symbol: String,
) : Token {
    companion object {
        fun isUnaryToken(
            position: Int,
            previousToken: Token,
        ): Boolean =
            position == 0 || previousToken is OperationToken ||
                previousToken is OpenBracketToken
    }
}
