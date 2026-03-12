package data

data class NumericToken(
    val number: Int,
) : Token {
    companion object {
        fun isNumeric(token: String): Boolean = token.toIntOrNull() != null
    }
}
