package ch06

import java.nio.file.{Files, Path}
import scala.collection.mutable.ListBuffer
import scala.util.Using

case class Sale(title: String, amount: Int)

object Resources:
  // #region write-sales
  def writeSales(file: Path, sales: List[Sale]): Unit =
    Using.resource(Files.newBufferedWriter(file)): writer =>
      sales.foreach(sale => writer.write(s"${sale.title},${sale.amount}\n"))
  // #endregion

  // #region around
  def opened[A](log: ListBuffer[String])(action: => A): A =
    log += "開店"
    try action
    finally log += "閉店"
  // #endregion

// #region reserve
class Stock(initial: Int):
  private var current = initial

  def reserve(quantity: Int): Boolean = synchronized:
    val enough = current >= quantity
    if enough then current -= quantity
    enough

  def remaining: Int = synchronized(current)
// #endregion
