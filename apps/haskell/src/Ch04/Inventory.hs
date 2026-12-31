module Ch04.Inventory
  ( Book (..)
  , PriceRange (..)
  , countByTag
  , expensiveTitlesByPublisher
  , priceRange
  ) where

import Data.Map.Strict (Map)
import Data.Map.Strict qualified as Map
import Data.Semigroup (Max (..), Min (..))

-- #region book
data Book = Book
  { title :: String
  , publisher :: String
  , price :: Int
  , stock :: Int
  , tags :: [String]
  }
-- #endregion

data PriceRange = PriceRange {lowest :: Int, highest :: Int}
  deriving (Eq, Show)

-- #region count
countByTag :: [Book] -> Map String Int
countByTag books = Map.fromListWith (+) [(tag, 1) | book <- books, tag <- tags book]
-- #endregion

-- #region expensive
expensiveTitlesByPublisher :: [Book] -> Map String [String]
expensiveTitlesByPublisher books =
  Map.fromListWith (flip (<>)) [(publisher book, expensiveTitle book) | book <- books]
  where
    expensiveTitle book = [title book | price book >= 3000]
-- #endregion

-- #region price-range
priceRange :: [Book] -> Maybe PriceRange
priceRange = fmap toRange . foldMap (\book -> Just (Min (price book), Max (price book)))
  where
    toRange (Min low, Max high) = PriceRange low high
-- #endregion
