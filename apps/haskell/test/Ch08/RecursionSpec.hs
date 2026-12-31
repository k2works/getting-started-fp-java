module Ch08.RecursionSpec (spec) where

import Ch08.Recursion
import Test.Hspec

spec :: Spec
spec = do
  it "100 万件の履歴でも、残高を求められる" $ do
    -- #region balance-use
    balance [5000, -2800, 1000] `shouldBe` 3200
    balance (replicate 1000000 3) `shouldBe` 3000000
    -- #endregion
    balance [] `shouldBe` 0

  it "図書カードの最少の枚数を求める" $ do
    -- #region fewest-use
    fewest 600 `shouldBe` 2
    fewest 50000 `shouldBe` 125
    -- #endregion
    fewest 0 `shouldBe` 0
