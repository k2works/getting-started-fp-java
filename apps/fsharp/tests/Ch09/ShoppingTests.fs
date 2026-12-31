module Ch09.ShoppingTests

open System.Threading
open System.Threading.Tasks
open Ch09.Shopping
open Xunit

// #region quotes
let private quotes =
    [ "駅前店", 2800, true; "港町店", 2650, true; "丘の上店", 2300, false ]
    |> List.map (fun (store, total, inStock) ->
        store,
        { Store = store
          Total = total
          InStock = inStock })
    |> Map.ofList

let private stores = quotes |> Map.keys |> List.ofSeq
// #endregion

[<Fact>]
let ``在庫のある店から、最も安い店を選ぶ`` () =
    // #region cheapest-use
    let best = stores |> cheapest (fun store -> quotes[store])
    Assert.Equal(Some "港町店", best |> Option.map _.Store)
    // #endregion
    Assert.Equal(None, [ "丘の上店" ] |> cheapest (fun store -> quotes[store]))

[<Fact>]
let ``すべての店への照会を、同時に進める`` () =
    // #region concurrent-use
    let allStarted = TaskCompletionSource()
    let started = ref 0

    let inquire store =
        async {
            if Interlocked.Increment started = stores.Length then
                allStarted.SetResult()

            do! allStarted.Task |> Async.AwaitTask
            return quotes[store]
        }

    let best =
        Async.RunSynchronously(stores |> cheapestConcurrently inquire, timeout = 10_000)

    Assert.Equal(Some "港町店", best |> Option.map _.Store)
// #endregion
