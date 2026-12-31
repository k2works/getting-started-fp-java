module Ch13.Report

open System

// #region parse
type Sale = { Store: string; Amount: int }

let private (|Number|_|) (text: string) =
    match Int32.TryParse text with
    | true, number -> Some number
    | _ -> None

let parse (line: string) : Result<Sale, string> =
    match line.Split ',' with
    | [| store; _; Number quantity; Number price |] ->
        Ok
            { Store = store
              Amount = quantity * price }
    | [| _; _; _; _ |] -> Error $"数値ではありません: {line}"
    | _ -> Error $"列の数が違います: {line}"
// #endregion

// #region summarize
type Report =
    { Totals: (string * int) list
      Failures: string list }

let summarize (lines: string list) : Report =
    let results = lines |> List.map parse

    { Totals =
        results
        |> List.choose Result.toOption
        |> List.groupBy _.Store
        |> List.map (fun (store, sales) -> store, sales |> List.sumBy _.Amount)
        |> List.sortBy (fun (store, amount) -> -amount, store)
      Failures =
        results
        |> List.choose (function
            | Error reason -> Some reason
            | Ok _ -> None) }
// #endregion

// #region render
let render (report: Report) : string list =
    [ "売上レポート"
      for store, amount in report.Totals do
          $"{store}: {amount} 円"
      $"合計: {report.Totals |> List.sumBy snd} 円"
      $"読めなかった行: {report.Failures.Length}" ]
// #endregion
