module Ch02.CatalogSpec (spec) where

import Ch02.Catalog
import Test.Hspec

titles :: [String]
titles = ["ラムダの森", "再帰の庭", "関数合成のレシピ", "はじめてのラムダ式", "型と証明"]

spec :: Spec
spec = do
  it "キーワードから条件を作る" $ do
    -- #region containing-use
    filter (containing "ラムダ") titles `shouldBe` ["ラムダの森", "はじめてのラムダ式"]
    filter (containing "再帰") titles `shouldBe` ["再帰の庭"]
    -- #endregion

  it "最初に見つかった書名を知らせる" $
    describeFirst "再帰" titles `shouldBe` "見つかりました: 再帰の庭"

  it "見つからなければ、その旨を知らせる" $
    describeFirst "圏論" titles `shouldBe` "該当なし"

  it "囲んだ書名を読点でつなぐ" $ do
    joinLabels ["ラムダの森", "再帰の庭", "型と証明"] `shouldBe` "『ラムダの森』、『再帰の庭』、『型と証明』"
    joinLabels [] `shouldBe` ""
