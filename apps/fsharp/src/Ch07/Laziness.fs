module Ch07.Laziness

// #region page
type BookPage =
    { Title: string
      Recommendations: Lazy<string list> }

let bookPage (title: string) (load: unit -> string list) =
    { Title = title
      Recommendations = lazy (load ()) }
// #endregion

// #region ship
let canShip (inStock: unit -> bool) (deliverable: unit -> bool) = inStock () && deliverable ()
// #endregion

// #region deliveries
let deliveries (first: int) (interval: int) : int seq =
    Seq.initInfinite (fun index -> first + index * interval)
// #endregion
