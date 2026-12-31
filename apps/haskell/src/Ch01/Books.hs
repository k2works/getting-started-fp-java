module Ch01.Books
  ( Book (..)
  , hasOutOfStock
  , totalReviewsOfHighlyRated
  , totalReviews
  ) where

-- #region book
data Book = Book
  { title :: String
  , rating :: Double
  , reviewCount :: Int
  , stock :: Int
  }
-- #endregion

-- #region out-of-stock
hasOutOfStock :: [Book] -> Bool
hasOutOfStock = any ((== 0) . stock)
-- #endregion

-- #region highly-rated
totalReviewsOfHighlyRated :: [Book] -> Int
totalReviewsOfHighlyRated = sum . map reviewCount . filter ((>= 4.0) . rating)
-- #endregion

-- #region total-reviews
totalReviews :: (Book -> Bool) -> [Book] -> Int
totalReviews condition = sum . map reviewCount . filter condition
-- #endregion
