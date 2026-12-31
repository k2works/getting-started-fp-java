module Ch12.Idioms

// #region featured
type Book =
    { Title: string
      Price: int
      Rating: float
      Stock: int }

let featured (books: Book list) : string list =
    books
    |> List.filter (fun book -> book.Stock > 0)
    |> List.filter (fun book -> book.Rating >= 4.0)
    |> List.sortByDescending _.Price
    |> List.truncate 2
    |> List.map _.Title
// #endregion

// #region capture
let discountLater (price: int) : int =
    let mutable rate = 90
    let discounted () = price * rate / 100
    rate <- 50
    discounted ()
// #endregion
