module Ch07.LazinessTests

open Ch07.Laziness
open Xunit

[<Fact>]
let ``おすすめは、見るまで準備しない。準備は 1 回だけ`` () =
    // #region page-use
    let loaded = ref 0

    let page =
        bookPage "ラムダの森" (fun () ->
            loaded.Value <- loaded.Value + 1
            [ "再帰の庭" ])

    Assert.Equal("ラムダの森", page.Title)
    Assert.Equal(0, loaded.Value)

    Assert.Equal<string list>([ "再帰の庭" ], page.Recommendations.Force())
    Assert.Equal<string list>([ "再帰の庭" ], page.Recommendations.Force())
    Assert.Equal(1, loaded.Value)
// #endregion

[<Fact>]
let ``在庫がなければ、配送先を照会しない`` () =
    // #region ship-use
    Assert.False(canShip (fun () -> false) (fun () -> failwith "配送先を照会した"))
    // #endregion
    Assert.True(canShip (fun () -> true) (fun () -> true))

[<Fact>]
let ``無限に続く配本日から、必要な分だけ取り出す`` () =
    // #region deliveries-use
    let days = deliveries 1 14

    Assert.Equal<int list>([ 1; 15; 29 ], days |> Seq.take 3 |> Seq.toList)
    Assert.Equal(5, days |> Seq.takeWhile (fun day -> day <= 60) |> Seq.length)
// #endregion
