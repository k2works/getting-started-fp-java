module Ch06.ResourcesTests

open System
open System.IO
open System.Threading.Tasks
open Ch06.Resources
open Xunit

[<Fact>]
let ``売上を 1 行ずつ書き出す`` () =
    let file = Path.GetTempFileName()

    writeSales file [ { Title = "ラムダの森"; Amount = 2800 }; { Title = "型と証明"; Amount = 5200 } ]

    Assert.Equal<string array>([| "ラムダの森,2800"; "型と証明,5200" |], File.ReadAllLines file)
    File.Delete file

[<Fact>]
let ``例外が起きても、閉店を記録する`` () =
    // #region around-use
    let log = ResizeArray<string>()

    opened log (fun () -> log.Add "販売")

    Assert.Throws<InvalidOperationException>(Action(fun () -> opened log (fun () -> invalidOp "停電")))
    |> ignore

    Assert.Equal<string list>([ "開店"; "販売"; "閉店"; "開店"; "閉店" ], List.ofSeq log)
    // #endregion

[<Fact>]
let ``100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない`` () =
    let stock = Stock 10
    let accepted = Array.zeroCreate<bool> 100

    Parallel.For(0, 100, (fun i -> accepted[i] <- stock.Reserve 1)) |> ignore

    Assert.Equal(10, accepted |> Array.filter id |> Array.length)
    Assert.Equal(0, stock.Remaining)
