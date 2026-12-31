package ch07

import org.scalatest.funsuite.AnyFunSuite
import ch07.Laziness.*

class LazinessSpec extends AnyFunSuite:
  test("おすすめは、見るまで準備しない。準備は 1 回だけ"):
    // #region page-use
    var loaded = 0
    val page = BookPage("ラムダの森", { loaded += 1; List("再帰の庭") })

    assert(page.title == "ラムダの森")
    assert(loaded == 0)

    assert(page.recommendations == List("再帰の庭"))
    assert(page.recommendations == List("再帰の庭"))
    assert(loaded == 1)
    // #endregion

  test("在庫がなければ、配送先を照会しない"):
    // #region ship-use
    assert(!canShip(false, sys.error("配送先を照会した")))
    // #endregion
    assert(canShip(true, true))

  test("無限に続く配本日から、必要な分だけ取り出す"):
    // #region deliveries-use
    val days = deliveries(1, 14)

    assert(days.take(3).toList == List(1, 15, 29))
    assert(days.takeWhile(_ <= 60).size == 5)
    // #endregion
