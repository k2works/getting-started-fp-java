package ch10

// #region validate
class LookupException(message: String) : Exception(message)

fun validate(input: String): Result<String> {
    val isbn = input.replace("-", "")
    return if (Regex("[0-9]{13}").matches(isbn) && checksum(isbn) % 10 == 0) {
        Result.success(isbn)
    } else {
        Result.failure(LookupException("ISBN が正しくありません: $input"))
    }
}

private fun checksum(isbn: String): Int =
    isbn.mapIndexed { i, digit -> digit.digitToInt() * if (i % 2 == 0) 1 else 3 }.sum()
// #endregion

// #region title-of
fun titleOf(input: String, find: (String) -> String): Result<String> =
    validate(input).mapCatching(find)
// #endregion

// #region all-titles
fun allTitles(inputs: List<String>, find: (String) -> String): Result<List<String>> =
    runCatching { inputs.map { titleOf(it, find).getOrThrow() } }
// #endregion
