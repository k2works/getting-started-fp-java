module Ch12.Idioms
  ( Book (..)
  , featured
  , discountLater
  ) where

import Data.List (sortOn)
import Data.Ord (Down (..))

-- #region featured
data Book = Book {title :: String, price :: Int, rating :: Double, stock :: Int}

featured :: [Book] -> [String]
featured =
  map title
    . take 2
    . sortOn (Down . price)
    . filter ((>= 4.0) . rating)
    . filter ((> 0) . stock)
-- #endregion

-- #region capture
discountLater :: Int -> (Int, Int)
discountLater amount = (discounted 90, discounted 50)
  where
    discounted rate = amount * rate `div` 100
-- #endregion
