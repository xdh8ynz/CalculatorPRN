fun String.splitInfixNotation(): List<String> =
    Regex("\\d+\\.\\d+|\\d+|[+\\-*/()^]")
        .findAll(this.replace(Regex("\\s+"), ""))
        .map {
            it.value
        }.toList()
