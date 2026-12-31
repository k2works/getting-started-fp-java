package ch10

import org.scalatest.funsuite.AnyFunSuite
import ch10.Lookup.*
import ch10.Lookup.LookupError.*

class LookupSpec extends AnyFunSuite:
  // #region source
  private val titles = Map("9780000000002" -> "ラムダの森", "9780000000019" -> "再帰の庭")

  private def find(isbn: String): Either[LookupError, String] =
    titles.get(isbn).toRight(NotFound(isbn))
  // #endregion

  test("失敗したら、その先の処理を飛ばす"):
    // #region title-of-use
    assert(titleOf("978-0-00-000000-2")(find) == Right("ラムダの森"))
    assert(titleOf("9780000000026")(find) == Left(NotFound("9780000000026")))
    assert(titleOf("978")(find) == Left(InvalidIsbn("978")))
    // #endregion
    assert(validate("9780000000001").isLeft)

  test("すべて成功したときだけ、リストを返す"):
    // #region all-titles-use
    assert(allTitles(List("9780000000002", "9780000000019"))(find) == Right(List("ラムダの森", "再帰の庭")))
    assert(allTitles(List("9780000000002", "9780000000026", "978"))(find) == Left(NotFound("9780000000026")))
    // #endregion
