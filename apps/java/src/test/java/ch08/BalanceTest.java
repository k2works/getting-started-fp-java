package ch08;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BalanceTest {

    // #region histories
    private static final List<Integer> SHORT = List.of(5_000, -2_800, 1_000);
    private static final List<Integer> LONG = Collections.nCopies(1_000_000, 3);
    // #endregion

    // #region recursive-test
    @Test
    @DisplayName("短い履歴なら、再帰で残高を求められる")
    void recursive() {
        assertThat(Balance.recursive(SHORT)).isEqualTo(3_200);
    }

    @Test
    @DisplayName("履歴が 100 万件になると、スタックがあふれる")
    void recursiveOverflows() {
        assertThatThrownBy(() -> Balance.recursive(LONG)).isInstanceOf(StackOverflowError.class);
    }
    // #endregion

    // #region tail-test
    @Test
    @DisplayName("末尾再帰に直しても、Java ではスタックがあふれる")
    void tailRecursiveOverflows() {
        assertThat(Balance.tailRecursive(SHORT, 0, 0)).isEqualTo(3_200);
        assertThatThrownBy(() -> Balance.tailRecursive(LONG, 0, 0))
            .isInstanceOf(StackOverflowError.class);
    }
    // #endregion

    // #region bounce-test
    @Test
    @DisplayName("トランポリンなら、100 万件でもスタックがあふれない")
    void bouncing() {
        assertThat(Balance.of(SHORT)).isEqualTo(3_200);
        assertThat(Balance.of(LONG)).isEqualTo(3_000_000);
    }
    // #endregion

    @Test
    @DisplayName("Stream の合計でも同じ結果になる")
    void reduced() {
        assertThat(Balance.reduced(SHORT)).isEqualTo(3_200);
        assertThat(Balance.reduced(LONG)).isEqualTo(3_000_000);
    }
}
