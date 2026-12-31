package ch10;

import static ch10.Stubs.BUSY;
import static ch10.Stubs.LAMBDA;
import static ch10.Stubs.RECURSION;
import static ch10.Stubs.UNKNOWN;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CatalogTest {

    // #region find-test
    @Test
    @DisplayName("失敗を、例外ではなく値で返す")
    void find() {
        assertThat(Catalog.find(LAMBDA, Stubs::find))
            .isEqualTo(Result.success(new Book(LAMBDA, "ラムダの森")));
        assertThat(Catalog.find(UNKNOWN, Stubs::find))
            .isEqualTo(Result.failure("見つかりません: 9780000000026"));
    }
    // #endregion

    // #region bug-test
    @Test
    @DisplayName("想定していない例外は、値にせずそのまま伝える")
    void unexpected() {
        assertThatThrownBy(() -> Catalog.find(LAMBDA, isbn -> new Book(isbn, isbn.substring(99))))
            .isInstanceOf(IndexOutOfBoundsException.class);
    }
    // #endregion

    // #region describe-test
    @Test
    @DisplayName("失敗も成功も、同じパイプラインに流す")
    void describe() {
        assertThat(Catalog.describe(List.of(LAMBDA, UNKNOWN, BUSY, RECURSION), Stubs::find))
            .containsExactly(
                "ラムダの森",
                "エラー: 見つかりません: 9780000000026",
                "エラー: 応答がありません: 9780000000033",
                "再帰の庭");
    }
    // #endregion

    // #region validate-test
    @Test
    @DisplayName("ISBN の桁数と検査数字を確かめる")
    void validate() {
        assertThat(Catalog.validate("978-0-00-000000-2")).isEqualTo(Result.success(LAMBDA));
        assertThat(Catalog.validate("9780000000001"))
            .isEqualTo(Result.failure("ISBN が正しくありません: 9780000000001"));
        assertThat(Catalog.validate("978"))
            .isEqualTo(Result.failure("ISBN が正しくありません: 978"));
    }
    // #endregion

    // #region chain-test
    @Test
    @DisplayName("失敗したら、その先の処理を飛ばす")
    void titleOf() {
        var asked = new ArrayList<String>();
        BookSource source = isbn -> {
            asked.add(isbn);
            return Stubs.find(isbn);
        };

        assertThat(Catalog.titleOf("978-0-00-000000-2", source)).isEqualTo(Result.success("ラムダの森"));
        assertThat(Catalog.titleOf(UNKNOWN, source))
            .isEqualTo(Result.failure("見つかりません: 9780000000026"));
        assertThat(Catalog.titleOf("978", source))
            .isEqualTo(Result.failure("ISBN が正しくありません: 978"));
        assertThat(asked).containsExactly(LAMBDA, UNKNOWN);
    }
    // #endregion

    // #region all-test
    @Test
    @DisplayName("すべて成功したときだけ、リストを返す")
    void all() {
        assertThat(Catalog.all(titles(LAMBDA, RECURSION)))
            .isEqualTo(Result.success(List.of("ラムダの森", "再帰の庭")));
        assertThat(Catalog.all(titles(LAMBDA, UNKNOWN, BUSY)))
            .isEqualTo(Result.failure("見つかりません: 9780000000026"));
        assertThat(Catalog.all(titles())).isEqualTo(Result.success(List.of()));
    }

    private static List<Result<String>> titles(String... isbns) {
        return Stream.of(isbns).map(isbn -> Catalog.titleOf(isbn, Stubs::find)).toList();
    }
    // #endregion
}
