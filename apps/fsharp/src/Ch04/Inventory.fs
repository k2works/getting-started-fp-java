module Ch04.Inventory

// #region book
type Book =
    { Title: string
      Publisher: string
      Price: int
      Stock: int
      Tags: string list }
// #endregion

type PriceRange = { Lowest: int; Highest: int }

// #region count
let countByTag (books: Book list) =
    books |> List.collect _.Tags |> List.countBy id |> Map.ofList
// #endregion

// #region expensive
let expensiveTitlesByPublisher (books: Book list) =
    books
    |> List.groupBy _.Publisher
    |> List.map (fun (publisher, group) ->
        publisher, group |> List.filter (fun book -> book.Price >= 3000) |> List.map _.Title)
    |> Map.ofList
// #endregion

// #region price-range
let priceRange (books: Book list) =
    let merge a b =
        { Lowest = min a.Lowest b.Lowest
          Highest = max a.Highest b.Highest }

    match books |> List.map (fun book -> { Lowest = book.Price; Highest = book.Price }) with
    | [] -> None
    | ranges -> Some(List.reduce merge ranges)
// #endregion
