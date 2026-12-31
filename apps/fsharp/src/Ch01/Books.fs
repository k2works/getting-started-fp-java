module Ch01.Books

// #region book
type Book =
    { Title: string
      Rating: float
      ReviewCount: int
      Stock: int }
// #endregion

// #region out-of-stock
let hasOutOfStock (books: Book list) =
    books |> List.exists (fun book -> book.Stock = 0)
// #endregion

// #region highly-rated
let totalReviewsOfHighlyRated (books: Book list) =
    books
    |> List.filter (fun book -> book.Rating >= 4.0)
    |> List.sumBy _.ReviewCount
// #endregion

// #region total-reviews
let totalReviews (condition: Book -> bool) (books: Book list) =
    books |> List.filter condition |> List.sumBy _.ReviewCount
// #endregion
