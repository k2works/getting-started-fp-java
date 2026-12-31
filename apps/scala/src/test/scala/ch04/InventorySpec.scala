package ch04

import org.scalatest.funsuite.AnyFunSuite
import ch04.Inventory.*

class InventorySpec extends AnyFunSuite:
  private val books = List(
    Book("ラムダの森", "青葉書房", 2800, 3, List("Java", "入門")),
    Book("再帰の庭", "山吹社", 3600, 0, List("理論", "Haskell")),
    Book("関数合成のレシピ", "青葉書房", 3200, 5, List("Java", "設計")),
    Book("はじめてのラムダ式", "若草出版", 2200, 8, List("Java", "入門")),
    Book("型と証明", "山吹社", 5200, 1, List("理論"))
  )

  test("タグごとに本の数を数える"):
    assert(countByTag(books) == Map("Haskell" -> 1, "Java" -> 3, "入門" -> 2, "理論" -> 2, "設計" -> 1))

  test("3,000 円以上の書名を出版社ごとに集める。該当がない出版社も残す"):
    assert(expensiveTitlesByPublisher(books) == Map(
      "山吹社" -> List("再帰の庭", "型と証明"),
      "若草出版" -> List(),
      "青葉書房" -> List("関数合成のレシピ")
    ))

  test("最安値と最高値を同時に求める"):
    assert(priceRange(books).contains(PriceRange(2200, 5200)))
    assert(priceRange(Nil).isEmpty)
