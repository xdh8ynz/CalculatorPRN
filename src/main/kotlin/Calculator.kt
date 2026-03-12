import data.CloseBracketToken
import data.ErrorMessage
import data.ErrorToken
import data.NumericToken
import data.OpenBracketToken
import data.OperationToken
import data.Token
import dev.forkhandles.result4k.Failure
import dev.forkhandles.result4k.Result4k
import dev.forkhandles.result4k.Success

class Calculator {
    companion object {
        // TODO: сделать приватным
        fun String.toToken(): Token =
            when {
                NumericToken.isNumeric(this) -> {
                    println("это числовой токен $this")
                    NumericToken(this.toInt())
                }

                OperationToken.isOperationToken(this) -> {
                    println("это токен операции $this")
                    OperationToken(this)
                }

                OpenBracketToken.isOpenBracketToken(this) -> {
                    println("это токен ( $this")
                    OpenBracketToken(this)
                }

                CloseBracketToken.isCloseBracketToken(this) -> {
                    println("это токен ) $this")
                    CloseBracketToken(this)
                }

                else -> {
                    ErrorToken(this)
                }
            }

        // TODO: сделать приватным
        // TODO: remove dev print
        // TODO: добавить получение унарного минуса
        fun splitIntoTokens(infixNotation: String): Result4k<List<Token>, ErrorMessage> =
            infixNotation
                .splitInfixNotation()
                .map {
                    it.toToken()
                }.let { tokens ->

                    if (tokens.any { it is ErrorToken }) {
                        return@let Failure(ErrorMessage("Error: failed to parse tokens"))
                    }

                    return@let Success(tokens)
                }
    }
}
