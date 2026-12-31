module Ch04.InventoryTests

open Ch04.Inventory
open Xunit

let private book title publisher price stock tags =
    { Title = title
      Publisher = publisher
      Price = price
      Stock = stock
      Tags = tags }

let private books =
    [ book "ラムダの森" "青葉書房" 2800 3 [ "Java"; "入門" ]
      book "再帰の庭" "山吹社" 3600 0 [ "理論"; "Haskell" ]
      book "関数合成のレシピ" "青葉書房" 3200 5 [ "Java"; "設計" ]
      book "はじめてのラムダ式" "若草出版" 2200 8 [ "Java"; "入門" ]
      book "型と証明" "山吹社" 5200 1 [ "理論" ] ]

[<Fact>]
let ``タグごとに本の数を数える`` () =
    let expected =
        Map.ofList
            [ "Haskell", 1
              "Java", 3
              "入門", 2
              "理論", 2
              "設計", 1 ]

    Assert.Equal<Map<string, int>>(expected, countByTag books)

[<Fact>]
let ``3000 円以上の書名を出版社ごとに集める。該当がない出版社も残す`` () =
    let expected =
        Map.ofList
            [ "山吹社", [ "再帰の庭"; "型と証明" ]
              "若草出版", []
              "青葉書房", [ "関数合成のレシピ" ] ]

    Assert.Equal<Map<string, string list>>(expected, expensiveTitlesByPublisher books)

[<Fact>]
let ``最安値と最高値を同時に求める`` () =
    Assert.Equal(Some { Lowest = 2200; Highest = 5200 }, priceRange books)
    Assert.Equal(None, priceRange [])
