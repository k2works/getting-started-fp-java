module Ch02.Catalog

// #region containing
let containing (keyword: string) (title: string) = title.Contains keyword
// #endregion

// #region describe-first
let describeFirst (prefix: string) (titles: string list) =
    titles
    |> List.tryFind _.StartsWith(prefix, System.StringComparison.Ordinal)
    |> Option.map (fun title -> $"見つかりました: {title}")
    |> Option.defaultValue "該当なし"
// #endregion

// #region join-labels
let joinLabels (titles: string list) =
    titles |> List.map (fun title -> $"『{title}』") |> String.concat "、"
// #endregion
