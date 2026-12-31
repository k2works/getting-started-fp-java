module Ch05.DesignSpec (spec) where

import Ch05.Design
import Data.Map.Strict qualified as Map
import Test.Hspec

items :: [Item]
items = [Item "ラムダの森" 2800, Item "はじめてのラムダ式" 2200, Item "型と証明" 5200]

spec :: Spec
spec = do
  it "価格の取得方法を渡して見積もる" $ do
    -- #region estimate-use
    estimate (const 1000) "ラムダの森" 3 `shouldBe` 3000

    let prices = Map.fromList [("ラムダの森", 2800), ("型と証明", 5200)]
    estimate (prices Map.!) "型と証明" 2 `shouldBe` 10400
    -- #endregion

  it "規則は渡した順に重なる" $ do
    -- #region rules-use
    applyRules [memberDiscount, coupon 500] 2800 `shouldBe` 2020
    applyRules [coupon 500, memberDiscount] 2800 `shouldBe` 2070
    -- #endregion
    applyRules [] 2800 `shouldBe` 2800
    applyRules [coupon 500] 300 `shouldBe` 0

  it "条件を並べて商品を探す" $ do
    -- #region search-use
    map title (search [titled "ラムダ", upTo 2500] items) `shouldBe` ["はじめてのラムダ式"]
    -- #endregion
    length (search [] items) `shouldBe` 3
