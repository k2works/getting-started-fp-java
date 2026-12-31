module Ch10.Lookup
  ( LookupError (..)
  , validate
  , titleOf
  , allTitles
  ) where

import Data.Char (digitToInt, isDigit)

-- #region validate
data LookupError = InvalidIsbn String | NotFound String
  deriving (Eq, Show)

validate :: String -> Either LookupError String
validate input
  | length isbn == 13 && all isDigit isbn && checksum `mod` 10 == 0 = Right isbn
  | otherwise = Left (InvalidIsbn input)
  where
    isbn = filter (/= '-') input
    checksum = sum (zipWith (*) (cycle [1, 3]) (map digitToInt isbn))
-- #endregion

-- #region title-of
titleOf :: (String -> Either LookupError String) -> String -> Either LookupError String
titleOf find input = do
  isbn <- validate input
  find isbn
-- #endregion

-- #region all-titles
allTitles :: (String -> Either LookupError String) -> [String] -> Either LookupError [String]
allTitles find = traverse (titleOf find)
-- #endregion
