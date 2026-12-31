module Ch03.Bookshelf
  ( Book (..)
  , isValidIsbn
  , sortByAuthorThenNewest
  , titlesByCategory
  ) where

import Data.Char (digitToInt, isDigit)
import Data.List (sortBy)
import Data.Map.Strict (Map)
import Data.Map.Strict qualified as Map
import Data.Ord (Down (..), comparing)

-- #region book
data Book = Book
  { title :: String
  , author :: String
  , category :: String
  , price :: Int
  , year :: Int
  }
-- #endregion

-- #region valid
isValidIsbn :: String -> Bool
isValidIsbn isbn = length digits == 13 && checksum `mod` 10 == 0
  where
    digits = map digitToInt (filter isDigit isbn)
    checksum = sum (zipWith (*) digits (cycle [1, 3]))
-- #endregion

-- #region author-newest
sortByAuthorThenNewest :: [Book] -> [Book]
sortByAuthorThenNewest = sortBy (comparing author <> comparing (Down . year))
-- #endregion

-- #region by-category
titlesByCategory :: [Book] -> Map String [String]
titlesByCategory books =
  Map.fromListWith (flip (<>)) [(category book, [title book]) | book <- books]
-- #endregion
