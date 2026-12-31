package ch09;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.data.Offset.offset;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region average-test
    @Test
    @DisplayName("送料込みの価格の平均を、並列でも正しく求める")
    void average() {
        var quotes = List.of(
            new Quote("駅前店", 2_800, 0, true),
            new Quote("港町店", 2_300, 350, true),
            new Quote("大学店", 2_500, 450, true));

        assertThat(Exercises.averageTotal(quotes)).isEqualTo(2_800.0, offset(0.01));
        assertThat(Exercises.averageTotal(List.of())).isZero();
    }
    // #endregion

    // #region cheapest-for-all-test
    @Test
    @DisplayName("すべての本をそろえられる店から、合計が最も安い店を選ぶ")
    void cheapestForAll() {
        var prices = Map.of("駅前店", 2_800, "港町店", 2_600, "丘の上店", 2_000);

        var best = Exercises.cheapestForAll(
            List.of("駅前店", "港町店", "丘の上店"),
            List.of("ラムダの森", "型と証明"),
            (store, title) -> new Quote(
                store, prices.get(store), 0, !(store.equals("丘の上店") && title.equals("型と証明"))));

        assertThat(best).contains(Map.entry("港町店", 5_200));
    }
    // #endregion
}
