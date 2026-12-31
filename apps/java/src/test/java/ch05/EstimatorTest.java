package ch05;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EstimatorTest {

    // #region stub-test
    @Test
    @DisplayName("価格の取得方法が何であっても、価格と数量から見積もる")
    void estimateWithStub() {
        var estimator = new Estimator(title -> 1_000);

        assertThat(estimator.estimate("ラムダの森", 3)).isEqualTo(3_000);
    }
    // #endregion

    // #region table-test
    @Test
    @DisplayName("価格表から取得した価格で見積もる")
    void estimateWithTable() {
        var prices = Map.of("ラムダの森", 2_800, "型と証明", 5_200);
        var estimator = new Estimator(prices::get);

        assertThat(estimator.estimate("型と証明", 2)).isEqualTo(10_400);
    }
    // #endregion
}
