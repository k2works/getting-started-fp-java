package ch06

import java.nio.file.Files
import java.util.concurrent.{Callable, Executors}
import org.scalatest.funsuite.AnyFunSuite
import scala.collection.mutable.ListBuffer
import scala.jdk.CollectionConverters.*
import scala.util.Using
import ch06.Resources.*

class ResourcesSpec extends AnyFunSuite:
  test("売上を 1 行ずつ書き出す"):
    val file = Files.createTempFile("sales", ".csv")

    writeSales(file, List(Sale("ラムダの森", 2800), Sale("型と証明", 5200)))

    assert(Files.readAllLines(file).asScala == List("ラムダの森,2800", "型と証明,5200"))
    Files.delete(file)

  test("例外が起きても、閉店を記録する"):
    // #region around-use
    val log = ListBuffer.empty[String]

    opened(log)(log += "販売")
    assertThrows[IllegalStateException](opened(log)(throw IllegalStateException("停電")))

    assert(log == List("開店", "販売", "閉店", "開店", "閉店"))
    // #endregion

  test("100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない"):
    val stock = Stock(10)

    val accepted = Using.resource(Executors.newVirtualThreadPerTaskExecutor()): executor =>
      val order: Callable[Boolean] = () => stock.reserve(1)
      List.fill(100)(executor.submit(order)).count(_.get())

    assert(accepted == 10)
    assert(stock.remaining == 0)
    assert(!stock.reserve(1))
