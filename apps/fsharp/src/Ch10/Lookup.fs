module Ch10.Lookup

open System

// #region validate
type LookupError =
    | InvalidIsbn of string
    | NotFound of string

let private checksum (isbn: string) =
    isbn
    |> Seq.mapi (fun i digit -> (int digit - int '0') * (if i % 2 = 0 then 1 else 3))
    |> Seq.sum

let validate (input: string) : Result<string, LookupError> =
    let isbn = input.Replace("-", "")

    if isbn.Length = 13 && Seq.forall Char.IsAsciiDigit isbn && checksum isbn % 10 = 0 then
        Ok isbn
    else
        Error(InvalidIsbn input)
// #endregion

// #region title-of
let titleOf (find: string -> Result<string, LookupError>) (input: string) : Result<string, LookupError> =
    validate input |> Result.bind find
// #endregion

// #region all-titles
let allTitles (find: string -> Result<string, LookupError>) (inputs: string list) : Result<string list, LookupError> =
    let add input rest =
        match titleOf find input with
        | Ok title -> rest |> Result.map (fun titles -> title :: titles)
        | Error error -> Error error

    List.foldBack add inputs (Ok [])
// #endregion
