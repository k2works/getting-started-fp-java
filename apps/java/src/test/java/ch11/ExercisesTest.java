package ch11;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {
    private static final List<Item> ITEMS = List.of(
        new Item("ラムダの森", 2_800, true),
        new Item("再帰の庭", 2_200, true),
        new Item("遅延の海", 1_800, true),
        new Item("合成の丘", 3_200, true));

    // #region price-range-test
    @Test
    @DisplayName("価格の範囲を求める")
    void priceRange() {
        assertThat(Exercises.priceRangeByLoop(ITEMS)).isEqualTo("1800〜3200 円");
        assertThat(Exercises.priceRange(ITEMS)).isEqualTo("1800〜3200 円");
    }
    // #endregion

    // #region first-pair-test
    @Test
    @DisplayName("ちょうどの金額になる組を、1 つだけ見つける")
    void firstPair() {
        assertThat(Exercises.firstPair(ITEMS, 5_000)).contains("ラムダの森・再帰の庭");
        assertThat(Exercises.firstPair(ITEMS, 3_600)).isEmpty();
    }
    // #endregion
}
