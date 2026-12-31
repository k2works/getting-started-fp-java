module Ch10.LookupTests

open Ch10.Lookup
open Xunit

// #region source
let private titles =
    Map.ofList [ "9780000000002", "ラムダの森"; "9780000000019", "再帰の庭" ]

let private find isbn =
    match Map.tryFind isbn titles with
    | Some title -> Ok title
    | None -> Error(NotFound isbn)
// #endregion

[<Fact>]
let ``失敗したら、その先の処理を飛ばす`` () =
    // #region title-of-use
    Assert.Equal(Ok "ラムダの森", titleOf find "978-0-00-000000-2")
    Assert.Equal(Error(NotFound "9780000000026"), titleOf find "9780000000026")
    Assert.Equal(Error(InvalidIsbn "978"), titleOf find "978")
    // #endregion
    Assert.Equal(Error(InvalidIsbn "9780000000001"), validate "9780000000001")

[<Fact>]
let ``すべて成功したときだけ、リストを返す`` () =
    // #region all-titles-use
    Assert.Equal(Ok [ "ラムダの森"; "再帰の庭" ], allTitles find [ "9780000000002"; "9780000000019" ])
    Assert.Equal(Error(NotFound "9780000000026"), allTitles find [ "9780000000002"; "9780000000026"; "978" ])
// #endregion
