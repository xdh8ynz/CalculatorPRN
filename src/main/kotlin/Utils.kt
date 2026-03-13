import data.CloseBracketToken
import data.ErrorToken
import data.MinusUnaryToken
import data.NumericToken
import data.OpenBracketToken
import data.OperationToken
import data.Token

fun String.splitInfixNotation(): List<String> =
    Regex("\\d+\\.\\d+|\\d+|[+\\-*/()^]")
        .findAll(this.replace(Regex("\\s+"), ""))
        .map {
            it.value
        }.toList()

fun Token.getPrecedence(): Int =
    when (this) {
        is OperationToken -> OperationToken.getPrecedence(this.symbol)
        is MinusUnaryToken -> OperationToken.getMaxPrecedence() + 1
        else -> 0
    }

fun Token.isRightAssociative() = this is MinusUnaryToken || this is OperationToken && this.symbol == "^"

fun Token.toStr() =
    when (this) {
        is CloseBracketToken -> ")"
        is OpenBracketToken -> "("
        is OperationToken -> this.symbol
        is MinusUnaryToken -> "-"
        is NumericToken -> this.number.toString()
        is ErrorToken -> ""
    }

fun String.toToken(): Token =
    when {
        NumericToken.isNumeric(this) -> {
            NumericToken(this.toInt())
        }

        OperationToken.isOperationToken(this) -> {
            OperationToken(this)
        }

        OpenBracketToken.isOpenBracketToken(this) -> {
            OpenBracketToken(this)
        }

        CloseBracketToken.isCloseBracketToken(this) -> {
            CloseBracketToken(this)
        }

        else -> {
            ErrorToken(this)
        }
    }
