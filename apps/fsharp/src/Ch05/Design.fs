module Ch05.Design

// #region item
type Item = { Title: string; Price: int }
// #endregion

// #region estimate
let estimate (findPrice: string -> int) (title: string) (quantity: int) = findPrice title * quantity
// #endregion

// #region rules
let memberDiscount (price: int) = price * 90 / 100

let coupon (amount: int) (price: int) = max 0 (price - amount)

let applyRules (rules: (int -> int) list) : int -> int = List.fold (>>) id rules
// #endregion

// #region search
let titled (keyword: string) (item: Item) = item.Title.Contains keyword

let upTo (price: int) (item: Item) = item.Price <= price

let search (conditions: (Item -> bool) list) (items: Item list) =
    items |> List.filter (fun item -> conditions |> List.forall (fun matches -> matches item))
// #endregion
