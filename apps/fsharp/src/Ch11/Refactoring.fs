module Ch11.Refactoring

// #region data
type Item = { Title: string; Price: int }

type Sale = { Store: string; Amount: int }
// #endregion

// #region weeks
let weeksUntil (budget: int) (price: int) : int =
    price
    |> Seq.unfold (fun current -> Some(current, current * 90 / 100))
    |> Seq.takeWhile (fun current -> current > budget)
    |> Seq.length
// #endregion

// #region totals
let totalsByStore (sales: Sale list) : Map<string, int> =
    sales
    |> List.groupBy _.Store
    |> List.map (fun (store, group) -> store, group |> List.sumBy _.Amount)
    |> Map.ofList
// #endregion

// #region pairs
let pairs (amount: int) (items: Item list) : (string * string) list =
    [ for i, first in List.indexed items do
          for second in List.skip (i + 1) items do
              if first.Price + second.Price = amount then
                  first.Title, second.Title ]
// #endregion
