module Ch09.Shopping
  ( Quote (..)
  , pick
  , cheapest
  , cheapestConcurrently
  ) where

import Control.Concurrent.Async (mapConcurrently)
import Data.Foldable (minimumBy)
import Data.List.NonEmpty (nonEmpty)
import Data.Ord (comparing)

-- #region quote
data Quote = Quote {store :: String, total :: Int, inStock :: Bool}
  deriving (Eq, Show)
-- #endregion

-- #region cheapest
pick :: [Quote] -> Maybe Quote
pick = fmap (minimumBy (comparing total)) . nonEmpty . filter inStock

cheapest :: (String -> Quote) -> [String] -> Maybe Quote
cheapest inquire = pick . map inquire
-- #endregion

-- #region concurrent
cheapestConcurrently :: (String -> IO Quote) -> [String] -> IO (Maybe Quote)
cheapestConcurrently inquire stores = pick <$> mapConcurrently inquire stores
-- #endregion
