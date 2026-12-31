package ch04;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    private static final List<Book> BOOKS = List.of(
        new Book("ラムダの森", "青葉書房", 2800, 3, List.of("Java", "入門")),
        new Book("再帰の庭", "山吹社", 3600, 0, List.of("理論", "Haskell")),
        new Book("関数合成のレシピ", "青葉書房", 3200, 5, List.of("Java", "設計")));

    // #region average-test
    @Test
    @DisplayName("出版社ごとに平均価格を求める")
    void averagePriceByPublisher() {
        assertThat(Exercises.averagePriceByPublisher(BOOKS))
            .isEqualTo(Map.of("青葉書房", 3_000.0, "山吹社", 3_600.0));
    }
    // #endregion

    // #region titles-by-tag-test
    @Test
    @DisplayName("タグから書名を引ける索引を作る")
    void titlesByTag() {
        assertThat(Exercises.titlesByTag(BOOKS)).isEqualTo(Map.of(
            "Java", List.of("ラムダの森", "関数合成のレシピ"),
            "入門", List.of("ラムダの森"),
            "理論", List.of("再帰の庭"),
            "Haskell", List.of("再帰の庭"),
            "設計", List.of("関数合成のレシピ")));
    }
    // #endregion
}
