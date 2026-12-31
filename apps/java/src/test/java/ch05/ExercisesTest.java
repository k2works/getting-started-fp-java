package ch05;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region at-least-test
    @Test
    @DisplayName("ほかの規則を重ねた後でも、下限の価格を守る")
    void atLeast() {
        assertThat(Pricing.apply(2_800, Pricing.coupon(2_500), Exercises.atLeast(1_000))).isEqualTo(1_000);
        assertThat(Pricing.apply(2_800, Pricing.coupon(500), Exercises.atLeast(1_000))).isEqualTo(2_300);
    }
    // #endregion

    // #region from-table-test
    @Test
    @DisplayName("価格表にない本は、決めておいた価格で見積もる")
    void fromTable() {
        var estimator = new Estimator(Exercises.fromTable(Map.of("ラムダの森", 2_800), 3_000));

        assertThat(estimator.estimate("ラムダの森", 2)).isEqualTo(5_600);
        assertThat(estimator.estimate("圏論の旅", 2)).isEqualTo(6_000);
    }
    // #endregion
}
