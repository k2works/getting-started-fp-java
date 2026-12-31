module Ch13.ReportTests

open Ch13.Report
open Xunit

// #region lines
let private lines =
    [ "駅前店,ラムダの森,2,2800"
      "港町店,再帰の庭,1,2200"
      "港町店,ラムダの森"
      "港町店,合成の丘,2,3200"
      "駅前店,遅延の海,二,1800" ]
// #endregion

[<Fact>]
let ``1 行を売上に変える`` () =
    // #region parse-use
    Assert.Equal(Ok { Store = "駅前店"; Amount = 5600 }, parse "駅前店,ラムダの森,2,2800")
    Assert.Equal(Error "数値ではありません: 駅前店,遅延の海,二,1800", parse "駅前店,遅延の海,二,1800")
// #endregion

[<Fact>]
let ``店ごとの売上と、読めなかった行をまとめる`` () =
    // #region summarize-use
    let expected =
        { Totals = [ "港町店", 8600; "駅前店", 5600 ]
          Failures = [ "列の数が違います: 港町店,ラムダの森"; "数値ではありません: 駅前店,遅延の海,二,1800" ] }

    Assert.Equal(expected, summarize lines)
    // #endregion
    Assert.Equal<(string * int) list>(
        [ "A 店", 1000; "C 店", 1000 ],
        (summarize [ "C 店,型と証明,1,1000"; "A 店,型と証明,1,1000" ]).Totals
    )

[<Fact>]
let ``レポートを文章にする`` () =
    // #region render-use
    Assert.Equal<string list>(
        [ "売上レポート"; "港町店: 8600 円"; "駅前店: 5600 円"; "合計: 14200 円"; "読めなかった行: 2" ],
        lines |> summarize |> render
    )
// #endregion
