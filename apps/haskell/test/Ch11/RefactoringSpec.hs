module Ch11.RefactoringSpec (spec) where

import Ch11.Refactoring
import Data.Map.Strict qualified as Map
import Test.Hspec

items :: [Item]
items = [Item "ラムダの森" 2800, Item "再帰の庭" 2200, Item "遅延の海" 1800, Item "合成の丘" 3200]

spec :: Spec
spec = do
  it "予算に収まる週を求める" $ do
    -- #region weeks-use
    weeksUntil 2000 2800 `shouldBe` 4
    -- #endregion
    weeksUntil 2800 2800 `shouldBe` 0

  it "店ごとの売上を合計する" $ do
    -- #region totals-use
    totalsByStore [Sale "駅前店" 2800, Sale "港町店" 2200, Sale "港町店" 2800]
      `shouldBe` Map.fromList [("駅前店", 2800), ("港町店", 5000)]
    -- #endregion

  it "ちょうどの金額になる 2 冊の組を探す" $ do
    -- #region pairs-use
    pairs 5000 items `shouldBe` [("ラムダの森", "再帰の庭"), ("遅延の海", "合成の丘")]
    -- #endregion
    pairs 3600 items `shouldBe` []
