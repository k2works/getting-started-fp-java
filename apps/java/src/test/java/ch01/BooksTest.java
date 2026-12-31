package ch01;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BooksTest {

    // #region fixture
    private static final List<Book> BOOKS = List.of(
        new Book("はじめてのラムダ式", 4.5, 120, 3),
        new Book("ストリームの歩き方", 3.8, 45, 0),
        new Book("関数合成のレシピ", 4.0, 80, 5),
        new Book("再帰の庭", 3.2, 10, 2),
        new Book("遅延評価の夜明け", 4.7, 200, 1));
    // #endregion

    // #region out-of-stock-test
    @Test
    @DisplayName("在庫が 0 の本が 1 冊でもあれば true を返す")
    void hasOutOfStock() {
        assertThat(Books.hasOutOfStock(BOOKS)).isTrue();
    }
    // #endregion

    @Test
    @DisplayName("すべての本に在庫があれば false を返す")
    void hasNoOutOfStock() {
        var inStock = List.of(new Book("再帰の庭", 3.2, 10, 2));

        assertThat(Books.hasOutOfStock(inStock)).isFalse();
        assertThat(ImperativeBooks.hasOutOfStock(inStock)).isFalse();
    }

    @Test
    @DisplayName("for 文版の在庫切れの判定も同じ結果になる")
    void imperativeHasOutOfStock() {
        assertThat(ImperativeBooks.hasOutOfStock(BOOKS)).isTrue();
    }

    // #region highly-rated-test
    @Test
    @DisplayName("評価が 4.0 以上の本のレビュー件数を合計する")
    void totalReviewsOfHighlyRated() {
        assertThat(Books.totalReviewsOfHighlyRated(BOOKS)).isEqualTo(400);
    }
    // #endregion

    @Test
    @DisplayName("for 文版のレビュー件数の合計も同じ結果になる")
    void imperativeTotalReviewsOfHighlyRated() {
        assertThat(ImperativeBooks.totalReviewsOfHighlyRated(BOOKS)).isEqualTo(400);
    }

    @Test
    @DisplayName("本が 1 冊もなければ、合計は 0 で在庫切れもない")
    void emptyBooks() {
        assertThat(Books.totalReviewsOfHighlyRated(List.of())).isZero();
        assertThat(Books.hasOutOfStock(List.of())).isFalse();
    }

    // #region total-reviews-test
    @Test
    @DisplayName("渡した条件に合う本のレビュー件数だけを合計する")
    void totalReviews() {
        assertThat(Books.totalReviews(BOOKS, book -> book.rating() >= 4.0)).isEqualTo(400);
        assertThat(Books.totalReviews(BOOKS, book -> book.stock() == 0)).isEqualTo(45);
        assertThat(Books.totalReviews(BOOKS, book -> true)).isEqualTo(455);
    }
    // #endregion

    // #region book-rule-test
    @Test
    @DisplayName("ラムダ式は、抽象メソッドが 1 つのインタフェースならどれにも渡せる")
    void bookRule() {
        BookRule isPopular = book -> book.reviewCount() >= 100;

        assertThat(isPopular.matches(BOOKS.get(0))).isTrue();
        assertThat(Books.totalReviews(BOOKS, isPopular::matches)).isEqualTo(320);
    }
    // #endregion
}
