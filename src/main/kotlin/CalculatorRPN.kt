import data.CloseBracketToken
import data.ErrorMessage
import data.ErrorToken
import data.MinusUnaryToken
import data.NumericToken
import data.OpenBracketToken
import data.OperationToken
import data.Token
import dev.forkhandles.result4k.Failure
import dev.forkhandles.result4k.Result4k
import dev.forkhandles.result4k.Success
import dev.forkhandles.result4k.onFailure
import java.util.Stack
import kotlin.math.pow

class CalculatorRPN : Calculator {
    override fun calculate(expression: String): Result4k<Double, ErrorMessage> =
        infixToRPN(expression).onFailure {
            return it
        }.let {
            val result =
                evalRPN(it).onFailure { error ->
                    return error
                }
            output(expression, it, result)
            Success(result)
        }

    private fun generateReport(
        expression: String,
        rpnTokens: List<Token>,
        result: Double,
    ): String =
        """
        ===
        Выражение $expression
        Обратная польская запись ${rpnTokens.joinToString(" ") { it.toStr() }}
        Результат $result
        ===
        """.trimIndent()

    private fun output(
        expression: String,
        rpnTokens: List<Token>,
        result: Double,
    ) {
        println(generateReport(expression, rpnTokens, result))
    }

    fun evalRPN(rpn: List<Token>): Result4k<Double, ErrorMessage> {
        val stack = Stack<Double>()

        for (token in rpn) {
            when (token) {
                is NumericToken -> stack.push(token.number.toDouble())
                is MinusUnaryToken -> {
                    if (stack.isEmpty()) return Failure(ErrorMessage())
                    stack.push(-stack.pop())
                }
                is OperationToken -> {
                    if (stack.size < 2) return Failure(ErrorMessage())

                    val right = stack.pop()
                    val left = stack.pop()

                    val result =
                        when (token.symbol) {
                            "+" -> left + right
                            "-" -> left - right
                            "*" -> left * right
                            "/" -> {
                                if (right == 0.0) return Failure(ErrorMessage())
                                left / right
                            }
                            "^" -> left.pow(right)
                            else -> return Failure(ErrorMessage())
                        }

                    stack.push(result)
                }
                else -> return Failure(ErrorMessage())
            }
        }

        if (stack.size != 1) {
            return Failure(ErrorMessage())
        }

        return Success(stack.pop())
    }

    fun validateInfix(tokens: List<Token>): Result4k<List<Token>, ErrorMessage> {
        var isCorrectInfix = true

        for (ind in 0 until tokens.size - 1) {
            val prevToken = tokens[ind]
            val currentToken = tokens[ind + 1]

            if (currentToken is OperationToken && prevToken is OperationToken) {
                isCorrectInfix = false
                break
            }

            if (prevToken is OpenBracketToken && currentToken is CloseBracketToken) {
                isCorrectInfix = false
                break
            }

            if (ind == 0 && (prevToken is CloseBracketToken || prevToken is OperationToken)) {
                isCorrectInfix = false
                break
            }

            if (ind + 1 == tokens.size - 1 && (currentToken is OpenBracketToken || currentToken is OperationToken)) {
                isCorrectInfix = false
                break
            }
        }

        if (isCorrectInfix) {
            return Success(tokens)
        } else {
            return Failure(ErrorMessage())
        }
    }

    fun infixToRPN(infix: String): Result4k<List<Token>, ErrorMessage> {
        val tokens =
            splitIntoTokens(infix).onFailure {
                return it
            }.let {
                validateInfix(it)
            }.onFailure {
                return it
            }

        val rpn = mutableListOf<Token>()
        val tokensStack = Stack<Token>()

        for (token in tokens) {
            when (token) {
                is NumericToken -> rpn.add(token)
                is OperationToken, is MinusUnaryToken -> {
                    while (tokensStack.isNotEmpty()) {
                        val topToken = tokensStack.peek()

                        if (topToken is OpenBracketToken) break

                        val topPrecedence = topToken.getPrecedence()
                        val tokenPrecedence = token.getPrecedence()

                        if ((topPrecedence > tokenPrecedence) || (
                                topPrecedence == tokenPrecedence && !token.isRightAssociative()
                            )
                        ) {
                            rpn.add(tokensStack.pop())
                        } else {
                            break
                        }
                    }
                    tokensStack.push(token)
                }
                is OpenBracketToken -> tokensStack.push(token)
                is CloseBracketToken -> {
                    if (tokensStack.isEmpty()) return Failure(ErrorMessage())

                    while (tokensStack.isNotEmpty() && tokensStack.peek() !is OpenBracketToken) {
                        rpn.add(tokensStack.pop())
                    }

                    if (tokensStack.isNotEmpty() && tokensStack.peek() is OpenBracketToken) {
                        tokensStack.pop()
                    } else {
                        return Failure(ErrorMessage())
                    }
                }

                is ErrorToken -> return Failure(ErrorMessage())
            }
        }

        while (tokensStack.isNotEmpty()) {
            val token = tokensStack.pop()
            if (token is OpenBracketToken || token is CloseBracketToken) {
                return Failure(ErrorMessage())
            }
            rpn.add(token)
        }

        return Success(rpn)
    }

    companion object {
        private fun List<Token>.processUnaryMinuses(): List<Token> {
            val tokens: MutableList<Token> = mutableListOf()
            for (ind in this.indices) {
                val token = this[ind]

                when {
                    (token !is OperationToken) || (token.symbol != "-") -> {
                        tokens.add(token)
                    }

                    MinusUnaryToken.isUnaryToken(
                        ind,
                        if (ind >= 1) this[ind - 1] else ErrorToken(""),
                    ) -> {
                        tokens.add(MinusUnaryToken(token.symbol))
                    }

                    else -> {
                        tokens.add(token)
                    }
                }
            }
            return tokens
        }

        private fun splitIntoTokens(infixNotation: String): Result4k<List<Token>, ErrorMessage> =
            infixNotation
                .splitInfixNotation()
                .map {
                    it.toToken()
                }.let { tokens ->

                    if (tokens.any { it is ErrorToken }) {
                        return@let Failure(ErrorMessage("Error: failed to parse tokens"))
                    }

                    return@let Success(tokens.processUnaryMinuses())
                }
    }
}
