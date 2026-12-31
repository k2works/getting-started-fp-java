package ch05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PricingTest {

    // #region no-rule-test
    @Test
    @DisplayName("規則がなければ、価格は変わらない")
    void withoutRules() {
        assertThat(Pricing.apply(2_800)).isEqualTo(2_800);
    }
    // #endregion

    // #region one-rule-test
    @Test
    @DisplayName("会員は 1 割引きになる")
    void memberDiscount() {
        assertThat(Pricing.apply(2_800, Pricing::memberDiscount)).isEqualTo(2_520);
    }

    @Test
    @DisplayName("割引券の額を引く。0 円より安くはならない")
    void coupon() {
        assertThat(Pricing.apply(2_800, Pricing.coupon(500))).isEqualTo(2_300);
        assertThat(Pricing.apply(300, Pricing.coupon(500))).isZero();
    }
    // #endregion

    // #region two-rules-test
    @Test
    @DisplayName("規則は渡した順に重なる。順番が変わると結果も変わる")
    void combinedRules() {
        assertThat(Pricing.apply(2_800, Pricing::memberDiscount, Pricing.coupon(500))).isEqualTo(2_020);
        assertThat(Pricing.apply(2_800, Pricing.coupon(500), Pricing::memberDiscount)).isEqualTo(2_070);
    }
    // #endregion
}
