module Ch04.InventorySpec (spec) where

import Ch04.Inventory
import Data.Map.Strict qualified as Map
import Test.Hspec

books :: [Book]
books =
  [ Book "ラムダの森" "青葉書房" 2800 3 ["Java", "入門"]
  , Book "再帰の庭" "山吹社" 3600 0 ["理論", "Haskell"]
  , Book "関数合成のレシピ" "青葉書房" 3200 5 ["Java", "設計"]
  , Book "はじめてのラムダ式" "若草出版" 2200 8 ["Java", "入門"]
  , Book "型と証明" "山吹社" 5200 1 ["理論"]
  ]

spec :: Spec
spec = do
  it "タグごとに本の数を数える" $
    countByTag books
      `shouldBe` Map.fromList
                 [ ("Haskell", 1)
                 , ("Java", 3)
                 , ("入門", 2)
                 , ("理論", 2)
                 , ("設計", 1)
                 ]

  it "3,000 円以上の書名を出版社ごとに集める。該当がない出版社も残す" $
    expensiveTitlesByPublisher books
      `shouldBe` Map.fromList
                 [ ("山吹社", ["再帰の庭", "型と証明"])
                 , ("若草出版", [])
                 , ("青葉書房", ["関数合成のレシピ"])
                 ]

  it "最安値と最高値を同時に求める" $ do
    priceRange books `shouldBe` Just PriceRange {lowest = 2200, highest = 5200}
    priceRange [] `shouldBe` Nothing
