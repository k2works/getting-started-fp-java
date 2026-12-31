package ch06;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.concurrent.Executors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StockTest {

    // #region reserve-test
    @Test
    @DisplayName("在庫が足りれば引き当て、足りなければ何もしない")
    void reserve() {
        var stock = new Stock(3);

        assertThat(stock.reserve(2)).isTrue();
        assertThat(stock.reserve(2)).isFalse();
        assertThat(stock.remaining()).isEqualTo(1);
    }
    // #endregion

    // #region concurrent-test
    @Test
    @DisplayName("100 人が同時に注文しても、在庫の 10 冊より多くは引き当てない")
    void reserveConcurrently() throws Exception {
        var stock = new Stock(10);

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var orders = IntStream.range(0, 100)
                .mapToObj(i -> executor.submit(() -> stock.reserve(1)))
                .toList();

            var accepted = 0;
            for (var order : orders) {
                accepted += order.get() ? 1 : 0;
            }
            assertThat(accepted).isEqualTo(10);
        }
        assertThat(stock.remaining()).isZero();
    }
    // #endregion

    // #region invalid-test
    @Test
    @DisplayName("数量が正でなければ例外を投げ、ロックは解放する")
    void invalidQuantity() {
        var stock = new Stock(3);

        assertThatThrownBy(() -> stock.reserve(0))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("数量は 1 以上にしてください: 0");
        assertThat(stock.isLocked()).isFalse();
    }
    // #endregion
}
