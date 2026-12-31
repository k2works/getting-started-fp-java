package ch08

import scala.annotation.tailrec
import scala.collection.mutable

object Recursion:
  // #region balance
  @tailrec
  def balance(amounts: List[Int], total: Long = 0): Long = amounts match
    case Nil          => total
    case head :: tail => balance(tail, total + head)
  // #endregion

  // #region fewest
  val cards = List(400, 300, 100)

  def fewest(amount: Int): Int =
    val known = mutable.Map(0 -> 0)
    def solve(rest: Int): Int =
      known.getOrElseUpdate(rest, 1 + cards.filter(_ <= rest).map(card => solve(rest - card)).min)
    solve(amount)
  // #endregion
