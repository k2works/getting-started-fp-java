package ch10;

import static ch10.Stubs.LAMBDA;
import static ch10.Stubs.RECURSION;
import static ch10.Stubs.UNKNOWN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WithExceptionsTest {

    // #region loop-test
    @Test
    @DisplayName("見つからない本があっても、残りを続ける")
    void loop() {
        assertThat(WithExceptions.describe(List.of(LAMBDA, UNKNOWN, RECURSION), Stubs::find))
            .containsExactly("ラムダの森", "エラー: 見つかりません: 9780000000026", "再帰の庭");
    }
    // #endregion

    // #region wrapped-test
    @Test
    @DisplayName("Stream の中で例外を投げると、残りを調べずに終わる")
    void wrapped() {
        var asked = new ArrayList<String>();
        BookSource source = isbn -> {
            asked.add(isbn);
            return Stubs.find(isbn);
        };

        assertThatThrownBy(() -> WithExceptions.titles(List.of(LAMBDA, UNKNOWN, RECURSION), source))
            .hasRootCauseMessage("見つかりません: 9780000000026");
        assertThat(asked).containsExactly(LAMBDA, UNKNOWN);
    }
    // #endregion

    @Test
    @DisplayName("失敗がなければ、書名を返す")
    void allFound() {
        assertThat(WithExceptions.titles(List.of(LAMBDA, RECURSION), Stubs::find))
            .containsExactly("ラムダの森", "再帰の庭");
    }
}
