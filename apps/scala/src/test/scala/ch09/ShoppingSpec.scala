package ch09

import java.util.concurrent.{CyclicBarrier, Executors, TimeUnit}
import org.scalatest.funsuite.AnyFunSuite
import scala.concurrent.{Await, ExecutionContext}
import scala.concurrent.duration.*
import ch09.Shopping.*

class ShoppingSpec extends AnyFunSuite:
  // #region quotes
  private val quotes = Map(
    "駅前店" -> Quote("駅前店", 2800),
    "港町店" -> Quote("港町店", 2650),
    "丘の上店" -> Quote("丘の上店", 2300, inStock = false)
  )
  // #endregion

  test("在庫のある店から、最も安い店を選ぶ"):
    // #region cheapest-use
    assert(cheapest(quotes.keys.toList)(quotes).map(_.store).contains("港町店"))
    // #endregion
    assert(cheapest(List("丘の上店"))(quotes).isEmpty)

  test("すべての店への照会を、同時に進める"):
    // #region concurrent-use
    given ExecutionContext =
      ExecutionContext.fromExecutor(Executors.newVirtualThreadPerTaskExecutor())
    val allStarted = CyclicBarrier(quotes.size)

    val best = cheapestConcurrently(quotes.keys.toList): store =>
      allStarted.await(10, TimeUnit.SECONDS)
      quotes(store)

    assert(Await.result(best, 20.seconds).map(_.store).contains("港町店"))
    // #endregion
