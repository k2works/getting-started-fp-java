package ch13

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class ReportTest : StringSpec({
    // #region lines
    val lines = listOf(
        "駅前店,ラムダの森,2,2800",
        "港町店,再帰の庭,1,2200",
        "港町店,ラムダの森",
        "港町店,合成の丘,2,3200",
        "駅前店,遅延の海,二,1800",
    )
    // #endregion

    "1 行を売上に変える" {
        // #region parse-use
        parse("駅前店,ラムダの森,2,2800") shouldBe Line.Parsed(Sale("駅前店", 5_600))
        parse("駅前店,遅延の海,二,1800") shouldBe Line.Failed("数値ではありません: 駅前店,遅延の海,二,1800")
        // #endregion
    }

    "店ごとの売上と、読めなかった行をまとめる" {
        // #region summarize-use
        summarize(lines) shouldBe Report(
            totals = listOf("港町店" to 8_600, "駅前店" to 5_600),
            failures = listOf("列の数が違います: 港町店,ラムダの森", "数値ではありません: 駅前店,遅延の海,二,1800"),
        )
        // #endregion
        summarize(listOf("C 店,型と証明,1,1000", "A 店,型と証明,1,1000")).totals shouldBe
            listOf("A 店" to 1_000, "C 店" to 1_000)
    }

    "レポートを文章にする" {
        // #region render-use
        render(summarize(lines)) shouldBe
            listOf("売上レポート", "港町店: 8600 円", "駅前店: 5600 円", "合計: 14200 円", "読めなかった行: 2")
        // #endregion
    }
})
