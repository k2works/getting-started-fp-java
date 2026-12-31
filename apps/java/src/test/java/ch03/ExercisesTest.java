package ch03;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region category-price-test
    @Test
    @DisplayName("分類の順に並べ、同じ分類の本は安い順に並べる")
    void sortByCategoryThenPrice() {
        var books = List.of(
            new Book("型と証明", "Chiba", "理論", 5200, 2023),
            new Book("ラムダの森", "Aoki", "入門", 2800, 2024),
            new Book("再帰の庭", "Chiba", "理論", 3600, 2021));

        assertThat(Exercises.sortByCategoryThenPrice(books).stream().map(Book::title))
            .containsExactly("ラムダの森", "再帰の庭", "型と証明");
    }
    // #endregion

    // #region check-digit-test
    @Test
    @DisplayName("先頭の 12 桁から検査数字を求める")
    void checkDigit() {
        assertThat(Exercises.checkDigit("978-4-9999-9999")).isEqualTo(6);
        assertThat(Exercises.checkDigit("978-4-0000-0000")).isEqualTo(0);
    }
    // #endregion
}
