package ch09;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ShoppingTest {

    // #region fixture
    private static final Map<String, Quote> QUOTES = Map.of(
        "駅前店", new Quote("駅前店", 2_800, 0, true),
        "港町店", new Quote("港町店", 2_300, 350, true),
        "大学店", new Quote("大学店", 2_500, 400, true),
        "丘の上店", new Quote("丘の上店", 2_000, 300, false));

    private static final List<String> STORES = List.of("駅前店", "港町店", "大学店", "丘の上店");
    // #endregion

    // #region cheapest-test
    @Test
    @DisplayName("在庫のある店から、送料込みで最も安い店を選ぶ")
    void cheapest() {
        assertThat(Shopping.cheapest(STORES, QUOTES::get)).contains(QUOTES.get("港町店"));
    }

    @Test
    @DisplayName("在庫のある店がなければ、空になる")
    void soldOut() {
        assertThat(Shopping.cheapest(List.of("丘の上店"), QUOTES::get)).isEmpty();
        assertThat(Shopping.cheapest(List.of(), QUOTES::get)).isEmpty();
    }
    // #endregion

    @Test
    @DisplayName("ループで書いても同じ結果になる")
    void loop() {
        assertThat(Shopping.cheapestByLoop(STORES, QUOTES::get)).contains(QUOTES.get("港町店"));
        assertThat(Shopping.cheapestByLoop(List.of("丘の上店"), QUOTES::get)).isEmpty();
    }

    // #region many
    private static final List<String> MANY =
        IntStream.rangeClosed(1, 1_000).mapToObj(i -> i + " 号店").toList();

    private static Quote quoteOf(String store) {
        var number = Integer.parseInt(store.split(" ")[0]);
        return new Quote(store, 2_000 + number % 7 * 100, 0, number % 3 != 0);
    }
    // #endregion

    // #region parallel-test
    @Test
    @DisplayName("並列にしても、同じ店を選ぶ。同額なら先の店を選ぶ")
    void parallel() {
        var expected = Shopping.cheapest(MANY, ShoppingTest::quoteOf);

        assertThat(expected).map(Quote::store).contains("7 号店");
        assertThat(Shopping.cheapestInParallel(MANY, ShoppingTest::quoteOf)).isEqualTo(expected);
    }
    // #endregion

    // #region associative-test
    @Test
    @DisplayName("どこから先にまとめても、結果は変わらない")
    void cheaperIsAssociative() {
        var quotes = MANY.stream().limit(15).map(ShoppingTest::quoteOf).toList();

        for (var a : quotes) {
            for (var b : quotes) {
                for (var c : quotes) {
                    assertThat(Shopping.cheaper(Shopping.cheaper(a, b), c))
                        .isEqualTo(Shopping.cheaper(a, Shopping.cheaper(b, c)));
                }
            }
        }
    }
    // #endregion

    // #region concurrent-test
    @Test
    @DisplayName("50 店への照会を、同時に進める")
    void concurrent() {
        var stores = MANY.subList(0, 50);
        var allStarted = new CyclicBarrier(stores.size());
        Function<String, Quote> inquire = store -> {
            await(allStarted);
            return quoteOf(store);
        };

        assertThat(Shopping.cheapestConcurrently(stores, inquire, stores.size()))
            .map(Quote::store).contains("7 号店");
    }

    private static void await(CyclicBarrier barrier) {
        try {
            barrier.await(10, TimeUnit.SECONDS);
        } catch (InterruptedException | BrokenBarrierException | TimeoutException e) {
            throw new IllegalStateException("全店への照会が同時に始まりませんでした", e);
        }
    }
    // #endregion
}
