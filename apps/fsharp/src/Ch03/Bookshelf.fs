module Ch03.Bookshelf

// #region book
type Book =
    { Title: string
      Author: string
      Category: string
      Price: int
      Year: int }
// #endregion

// #region valid
let isValidIsbn (isbn: string) =
    let digits =
        isbn |> Seq.filter System.Char.IsDigit |> Seq.map (fun c -> int c - int '0') |> Seq.toList

    let weighted = digits |> List.mapi (fun i digit -> if i % 2 = 0 then digit else digit * 3)
    digits.Length = 13 && List.sum weighted % 10 = 0
// #endregion

// #region author-newest
let sortByAuthorThenNewest (books: Book list) =
    books |> List.sortBy (fun book -> book.Author, -book.Year)
// #endregion

// #region by-category
let titlesByCategory (books: Book list) =
    books
    |> List.groupBy _.Category
    |> List.map (fun (category, group) -> category, group |> List.map _.Title)
    |> Map.ofList
// #endregion
