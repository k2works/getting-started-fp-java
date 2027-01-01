package ch12;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {
    private static final List<Book> BOOKS = List.of(
        new Book("ラムダの森", "技術", 2_800, 4.6, 5),
        new Book("再帰の庭", "技術", 2_200, 4.1, 3),
        new Book("遅延の海", "小説", 1_800, 4.5, 0));

    // #region stock-value-test
    @Test
    @DisplayName("分類の在庫の金額を合計する")
    void stockValue() {
        assertThat(Exercises.stockValueBefore(BOOKS, "技術")).isEqualTo(20_600);
        assertThat(Exercises.stockValue(BOOKS, "技術")).isEqualTo(20_600);
        assertThat(Exercises.stockValue(BOOKS, "小説")).isZero();
    }
    // #endregion

    // #region ranking-test
    @Test
    @DisplayName("順位を付ける")
    void ranking() {
        assertThat(Exercises.rankingBefore(BOOKS)).containsExactly("1 位 ラムダの森", "2 位 再帰の庭", "3 位 遅延の海");
        assertThat(Exercises.ranking(BOOKS)).containsExactly("1 位 ラムダの森", "2 位 再帰の庭", "3 位 遅延の海");
    }
    // #endregion
}
