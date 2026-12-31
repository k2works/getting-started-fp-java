module Ch06.Resources

open System.IO

type Sale = { Title: string; Amount: int }

// #region write-sales
let writeSales (file: string) (sales: Sale list) =
    use writer = new StreamWriter(file)

    for sale in sales do
        writer.Write $"{sale.Title},{sale.Amount}\n"
// #endregion

// #region around
let opened (log: ResizeArray<string>) (action: unit -> 'a) =
    log.Add "開店"

    try
        action ()
    finally
        log.Add "閉店"
// #endregion

// #region reserve
type Stock(initial: int) =
    let gate = obj ()
    let mutable remaining = initial

    member _.Reserve(quantity: int) =
        lock gate (fun () ->
            let enough = remaining >= quantity
            if enough then remaining <- remaining - quantity
            enough)

    member _.Remaining = lock gate (fun () -> remaining)
// #endregion
