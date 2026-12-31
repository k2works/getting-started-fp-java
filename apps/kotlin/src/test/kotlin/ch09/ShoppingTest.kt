package ch09

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeout

class ShoppingTest : StringSpec({
    // #region quotes
    val quotes = mapOf(
        "駅前店" to Quote("駅前店", 2_800),
        "港町店" to Quote("港町店", 2_650),
        "丘の上店" to Quote("丘の上店", 2_300, inStock = false),
    )
    // #endregion

    "在庫のある店から、最も安い店を選ぶ" {
        // #region cheapest-use
        cheapest(quotes.keys.toList(), quotes::getValue)?.store shouldBe "港町店"
        // #endregion
        cheapest(listOf("丘の上店"), quotes::getValue) shouldBe null
    }

    "すべての店への照会を、同時に進める" {
        // #region concurrent-use
        val allStarted = CompletableDeferred<Unit>()
        var started = 0

        val best = withTimeout(10.seconds) {
            cheapestConcurrently(quotes.keys.toList()) { store ->
                if (++started == quotes.size) allStarted.complete(Unit)
                allStarted.await()
                quotes.getValue(store)
            }
        }

        best?.store shouldBe "港町店"
        // #endregion
    }
})
