module Ch08.Recursion

open System.Collections.Generic

// #region balance
let balance (amounts: int list) : int64 =
    let rec loop total remaining =
        match remaining with
        | [] -> total
        | head :: tail -> loop (total + int64 head) tail

    loop 0L amounts
// #endregion

// #region fewest
let cards = [ 400; 300; 100 ]

let fewest (amount: int) : int =
    let known = Dictionary<int, int>()

    let rec solve rest =
        match known.TryGetValue rest with
        | true, count -> count
        | _ when rest = 0 -> 0
        | _ ->
            let count =
                1 + (cards |> List.filter (fun card -> card <= rest) |> List.map (fun card -> solve (rest - card)) |> List.min)

            known[rest] <- count
            count

    solve amount
// #endregion
