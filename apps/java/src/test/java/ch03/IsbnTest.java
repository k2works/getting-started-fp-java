package ch03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IsbnTest {

    // #region chars-test
    @Test
    @DisplayName("chars が返すのは文字ではなく int の並びである")
    void charsReturnsInts() {
        assertThat("978".chars().boxed()).containsExactly(57, 55, 56);
        assertThat("978".chars().mapToObj(c -> (char) c)).containsExactly('9', '7', '8');
    }
    // #endregion

    // #region digits-test
    @Test
    @DisplayName("ハイフンを除いて、数字を数値の並びに変える")
    void digits() {
        assertThat(Isbn.digits("978-4")).containsExactly(9, 7, 8, 4);
    }
    // #endregion

    // #region valid-test
    @Test
    @DisplayName("検査数字が合う 13 桁の番号を正しいと判定する")
    void valid() {
        assertThat(Isbn.isValid("978-4-9999-9999-6")).isTrue();
    }

    @Test
    @DisplayName("1 桁の誤り、桁数の不足、空文字列を誤りと判定する")
    void invalid() {
        assertThat(Isbn.isValid("978-4-9999-9998-6")).isFalse();
        assertThat(Isbn.isValid("978-4-9999-9999")).isFalse();
        assertThat(Isbn.isValid("")).isFalse();
    }
    // #endregion
}
