package ch10

object Lookup:
  // #region validate
  enum LookupError:
    case InvalidIsbn(input: String)
    case NotFound(isbn: String)

  def validate(input: String): Either[LookupError, String] =
    val isbn = input.replace("-", "")
    Either.cond(
      isbn.matches("[0-9]{13}") && checksum(isbn) % 10 == 0,
      isbn,
      LookupError.InvalidIsbn(input)
    )

  private def checksum(isbn: String): Int =
    isbn.map(_.asDigit).zipWithIndex.map((digit, i) => if i % 2 == 0 then digit else digit * 3).sum
  // #endregion

  // #region title-of
  def titleOf(input: String)(find: String => Either[LookupError, String]): Either[LookupError, String] =
    for
      isbn <- validate(input)
      title <- find(isbn)
    yield title
  // #endregion

  // #region all-titles
  def allTitles(inputs: List[String])(
      find: String => Either[LookupError, String]
  ): Either[LookupError, List[String]] =
    inputs.map(titleOf(_)(find)).partitionMap(identity) match
      case (Nil, titles) => Right(titles)
      case (error :: _, _) => Left(error)
  // #endregion
