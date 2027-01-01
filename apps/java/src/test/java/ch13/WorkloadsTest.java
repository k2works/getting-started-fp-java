package ch13;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WorkloadsTest {

    // #region same-result-test
    @Test
    @DisplayName("ループ、Stream、並列で、同じ合計になる")
    void sameResult() {
        List<Sale> sales = IntStream.range(0, 10_000)
            .mapToObj(i -> new Sale("店" + i % 10, "本" + i, i % 3, 1_000))
            .toList();

        assertThat(Workloads.loop(sales)).isEqualTo(9_999_000L);
        assertThat(Workloads.stream(sales)).isEqualTo(9_999_000L);
        assertThat(Workloads.parallel(sales)).isEqualTo(9_999_000L);
    }
    // #endregion
}
