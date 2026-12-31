module Ch02.CatalogTests

open Ch02.Catalog
open Xunit

let private titles = [ "ラムダの森"; "再帰の庭"; "関数合成のレシピ"; "はじめてのラムダ式"; "型と証明" ]

[<Fact>]
let ``キーワードから条件を作る`` () =
    // #region containing-use
    Assert.Equal<string list>([ "ラムダの森"; "はじめてのラムダ式" ], titles |> List.filter (containing "ラムダ"))
    Assert.Equal<string list>([ "再帰の庭" ], titles |> List.filter (containing "再帰"))
    // #endregion

[<Fact>]
let ``最初に見つかった書名を知らせる`` () =
    Assert.Equal("見つかりました: 再帰の庭", titles |> describeFirst "再帰")

[<Fact>]
let ``見つからなければ、その旨を知らせる`` () =
    Assert.Equal("該当なし", titles |> describeFirst "圏論")

[<Fact>]
let ``囲んだ書名を読点でつなぐ`` () =
    Assert.Equal("『ラムダの森』、『再帰の庭』、『型と証明』", joinLabels [ "ラムダの森"; "再帰の庭"; "型と証明" ])
    Assert.Equal("", joinLabels [])
