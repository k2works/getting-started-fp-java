module Ch10.LookupSpec (spec) where

import Ch10.Lookup
import Test.Hspec

-- #region source
find :: String -> Either LookupError String
find isbn = maybe (Left (NotFound isbn)) Right (lookup isbn titles)
  where
    titles = [("9780000000002", "ラムダの森"), ("9780000000019", "再帰の庭")]
-- #endregion

spec :: Spec
spec = do
  it "失敗したら、その先の処理を飛ばす" $ do
    -- #region title-of-use
    titleOf find "978-0-00-000000-2" `shouldBe` Right "ラムダの森"
    titleOf find "9780000000026" `shouldBe` Left (NotFound "9780000000026")
    titleOf find "978" `shouldBe` Left (InvalidIsbn "978")
    -- #endregion
    validate "9780000000001" `shouldBe` Left (InvalidIsbn "9780000000001")

  it "すべて成功したときだけ、リストを返す" $ do
    -- #region all-titles-use
    allTitles find ["9780000000002", "9780000000019"] `shouldBe` Right ["ラムダの森", "再帰の庭"]
    allTitles find ["9780000000002", "9780000000026", "978"]
      `shouldBe` Left (NotFound "9780000000026")
    -- #endregion
