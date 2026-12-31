package ch01;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    private static final List<Book> BOOKS = List.of(
        new Book("はじめてのラムダ式", 4.5, 120, 3),
        new Book("ストリームの歩き方", 3.8, 45, 0),
        new Book("関数合成のレシピ", 4.0, 80, 5),
        new Book("再帰の庭", 3.2, 10, 2),
        new Book("遅延評価の夜明け", 4.7, 200, 1));

    // #region titles-test
    @Test
    @DisplayName("評価が 4.0 以上の本の書名を並べる")
    void titlesOfHighlyRated() {
        assertThat(Exercises.titlesOfHighlyRated(BOOKS))
            .containsExactly("はじめてのラムダ式", "関数合成のレシピ", "遅延評価の夜明け");
    }
    // #endregion

    // #region except-test
    @Test
    @DisplayName("条件に合わない本のレビュー件数を合計する")
    void totalReviewsExcept() {
        assertThat(Exercises.totalReviewsExcept(BOOKS, book -> book.rating() >= 4.0)).isEqualTo(55);
    }
    // #endregion
}
