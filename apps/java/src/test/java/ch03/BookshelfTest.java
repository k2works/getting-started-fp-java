package ch03;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BookshelfTest {

    // #region fixture
    private static final List<Book> BOOKS = List.of(
        new Book("ラムダの森", "Aoki", "入門", 2800, 2024),
        new Book("再帰の庭", "Chiba", "理論", 3600, 2021),
        new Book("関数合成のレシピ", "Baba", "実践", 3200, 2025),
        new Book("はじめてのラムダ式", "Aoki", "入門", 2200, 2026),
        new Book("型と証明", "Chiba", "理論", 5200, 2023));
    // #endregion

    private static List<String> titles(List<Book> books) {
        return books.stream().map(Book::title).toList();
    }

    // #region by-price-test
    @Test
    @DisplayName("価格の安い順に並べる。元のリストは変わらない")
    void sortByPrice() {
        assertThat(titles(Bookshelf.sortByPrice(BOOKS)))
            .containsExactly("はじめてのラムダ式", "ラムダの森", "関数合成のレシピ", "再帰の庭", "型と証明");
        assertThat(BOOKS.getFirst().title()).isEqualTo("ラムダの森");
    }

    @Test
    @DisplayName("価格の高い順に並べる")
    void sortByPriceDescending() {
        assertThat(titles(Bookshelf.sortByPriceDescending(BOOKS)))
            .containsExactly("型と証明", "再帰の庭", "関数合成のレシピ", "ラムダの森", "はじめてのラムダ式");
    }
    // #endregion

    @Test
    @DisplayName("差の計算を書いた並べ替えも同じ結果になる")
    void sortByPriceWithLambda() {
        assertThat(Bookshelf.sortByPriceWithLambda(BOOKS)).isEqualTo(Bookshelf.sortByPrice(BOOKS));
    }

    // #region author-newest-test
    @Test
    @DisplayName("著者の順に並べ、同じ著者の本は新しい順に並べる")
    void sortByAuthorThenNewest() {
        assertThat(titles(Bookshelf.sortByAuthorThenNewest(BOOKS)))
            .containsExactly("はじめてのラムダ式", "ラムダの森", "関数合成のレシピ", "型と証明", "再帰の庭");
    }
    // #endregion

    // #region by-category-test
    @Test
    @DisplayName("分類ごとに書名をまとめる")
    void titlesByCategory() {
        assertThat(Bookshelf.titlesByCategory(BOOKS)).isEqualTo(Map.of(
            "入門", List.of("ラムダの森", "はじめてのラムダ式"),
            "実践", List.of("関数合成のレシピ"),
            "理論", List.of("再帰の庭", "型と証明")));
    }
    // #endregion

    // #region priciest-test
    @Test
    @DisplayName("分類ごとに最も高い本の書名を選ぶ")
    void priciestByCategory() {
        assertThat(Bookshelf.priciestByCategory(BOOKS)).isEqualTo(Map.of(
            "入門", "ラムダの森",
            "実践", "関数合成のレシピ",
            "理論", "型と証明"));
    }
    // #endregion
}
