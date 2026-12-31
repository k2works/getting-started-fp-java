module Ch09.Shopping

// #region quote
type Quote =
    { Store: string
      Total: int
      InStock: bool }
// #endregion

// #region cheapest
let pick (quotes: Quote seq) : Quote option =
    quotes
    |> Seq.filter _.InStock
    |> Seq.sortBy _.Total
    |> Seq.tryHead

let cheapest (inquire: string -> Quote) (stores: string list) = stores |> List.map inquire |> pick
// #endregion

// #region concurrent
let cheapestConcurrently (inquire: string -> Async<Quote>) (stores: string list) : Async<Quote option> =
    async {
        let! quotes = stores |> List.map inquire |> Async.Parallel
        return pick quotes
    }
// #endregion
