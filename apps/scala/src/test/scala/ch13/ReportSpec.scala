package ch13

import org.scalatest.funsuite.AnyFunSuite
import ch13.SalesReport.*

class ReportSpec extends AnyFunSuite:
  // #region lines
  private val lines = List(
    "駅前店,ラムダの森,2,2800",
    "港町店,再帰の庭,1,2200",
    "港町店,ラムダの森",
    "港町店,合成の丘,2,3200",
    "駅前店,遅延の海,二,1800"
  )
  // #endregion

  test("1 行を売上に変える"):
    // #region parse-use
    assert(parse("駅前店,ラムダの森,2,2800") == Right(Sale("駅前店", 5600)))
    assert(parse("駅前店,遅延の海,二,1800") == Left("数値ではありません: 駅前店,遅延の海,二,1800"))
    // #endregion

  test("店ごとの売上と、読めなかった行をまとめる"):
    // #region summarize-use
    assert(
      summarize(lines) == Report(
        totals = List("港町店" -> 8600, "駅前店" -> 5600),
        failures = List("列の数が違います: 港町店,ラムダの森", "数値ではありません: 駅前店,遅延の海,二,1800")
      )
    )
    // #endregion
    assert(
      summarize(List("C 店,型と証明,1,1000", "A 店,型と証明,1,1000")).totals == List("A 店" -> 1000, "C 店" -> 1000)
    )

  test("レポートを文章にする"):
    // #region render-use
    assert(
      render(summarize(lines)) ==
        List("売上レポート", "港町店: 8600 円", "駅前店: 5600 円", "合計: 14200 円", "読めなかった行: 2")
    )
    // #endregion
