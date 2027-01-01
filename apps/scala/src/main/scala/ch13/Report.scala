package ch13

object SalesReport:
  // #region parse
  case class Sale(store: String, amount: Int)

  def parse(line: String): Either[String, Sale] =
    line.split(",") match
      case Array(store, _, quantity, price) =>
        quantity.toIntOption
          .zip(price.toIntOption)
          .map((quantity, price) => Sale(store, quantity * price))
          .toRight(s"数値ではありません: $line")
      case _ => Left(s"列の数が違います: $line")
  // #endregion

  // #region summarize
  case class Report(totals: List[(String, Int)], failures: List[String])

  def summarize(lines: List[String]): Report =
    val (failures, sales) = lines.partitionMap(parse)
    val totals = sales.groupMapReduce(_.store)(_.amount)(_ + _)
    Report(totals.toList.sortBy((store, amount) => (-amount, store)), failures)
  // #endregion

  // #region render
  def render(report: Report): List[String] =
    List("売上レポート")
      ++ report.totals.map((store, amount) => s"$store: $amount 円")
      ++ List(s"合計: ${report.totals.map(_._2).sum} 円", s"読めなかった行: ${report.failures.size}")
  // #endregion
