package ch03

import org.scalatest.funsuite.AnyFunSuite
import ch03.Bookshelf.*

class BookshelfSpec extends AnyFunSuite:
  private val books = List(
    Book("ラムダの森", "Aoki", "入門", 2800, 2024),
    Book("再帰の庭", "Chiba", "理論", 3600, 2021),
    Book("関数合成のレシピ", "Baba", "実践", 3200, 2025),
    Book("はじめてのラムダ式", "Aoki", "入門", 2200, 2026),
    Book("型と証明", "Chiba", "理論", 5200, 2023)
  )

  test("検査数字が合う 13 桁の番号を正しいと判定する"):
    assert(isValidIsbn("978-4-9999-9999-6"))

  test("1 桁の誤り、桁数の不足、空文字列を誤りと判定する"):
    assert(!isValidIsbn("978-4-9999-9998-6"))
    assert(!isValidIsbn("978-4-9999-9999"))
    assert(!isValidIsbn(""))

  test("著者の順に並べ、同じ著者の本は新しい順に並べる"):
    assert(
      sortByAuthorThenNewest(books).map(_.title) ==
        List("はじめてのラムダ式", "ラムダの森", "関数合成のレシピ", "型と証明", "再帰の庭")
    )

  test("分類ごとに書名をまとめる"):
    assert(titlesByCategory(books) == Map(
      "入門" -> List("ラムダの森", "はじめてのラムダ式"),
      "実践" -> List("関数合成のレシピ"),
      "理論" -> List("再帰の庭", "型と証明")
    ))
