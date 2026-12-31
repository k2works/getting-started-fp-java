package ch04;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InventoryTest {

    // #region fixture
    private static final List<Book> BOOKS = List.of(
        new Book("ラムダの森", "青葉書房", 2800, 3, List.of("Java", "入門")),
        new Book("再帰の庭", "山吹社", 3600, 0, List.of("理論", "Haskell")),
        new Book("関数合成のレシピ", "青葉書房", 3200, 5, List.of("Java", "設計")),
        new Book("はじめてのラムダ式", "若草出版", 2200, 8, List.of("Java", "入門")),
        new Book("型と証明", "山吹社", 5200, 1, List.of("理論")));
    // #endregion

    // #region summary-test
    @Test
    @DisplayName("価格の統計をまとめて求める")
    void priceSummary() {
        var summary = Inventory.priceSummary(BOOKS);

        assertThat(summary.getCount()).isEqualTo(5);
        assertThat(summary.getSum()).isEqualTo(17_000);
        assertThat(summary.getAverage()).isEqualTo(3_400.0);
        assertThat(summary.getMin()).isEqualTo(2_200);
        assertThat(summary.getMax()).isEqualTo(5_200);
    }
    // #endregion

    // #region tags-test
    @Test
    @DisplayName("map では、本ごとのタグのリストが並ぶ")
    void tagsPerBook() {
        assertThat(Inventory.tagsPerBook(BOOKS)).containsExactly(
            List.of("Java", "入門"),
            List.of("理論", "Haskell"),
            List.of("Java", "設計"),
            List.of("Java", "入門"),
            List.of("理論"));
    }

    @Test
    @DisplayName("flatMap では、すべてのタグが 1 列に並ぶ")
    void allTags() {
        assertThat(Inventory.allTags(BOOKS)).containsExactly("Java", "入門", "理論", "Haskell", "設計");
    }
    // #endregion

    // #region match-test
    @Test
    @DisplayName("在庫のない本や、特定のタグの本があるかを調べる")
    void match() {
        assertThat(Inventory.allInStock(BOOKS)).isFalse();
        assertThat(Inventory.anyTagged(BOOKS, "Haskell")).isTrue();
        assertThat(Inventory.anyTagged(BOOKS, "Rust")).isFalse();
    }

    @Test
    @DisplayName("本が 1 冊もなければ、すべて在庫ありと判定される")
    void matchEmpty() {
        assertThat(Inventory.allInStock(List.of())).isTrue();
        assertThat(Inventory.anyTagged(List.of(), "Java")).isFalse();
    }
    // #endregion

    // #region partition-test
    @Test
    @DisplayName("在庫の有無で書名を 2 つに分ける")
    void titlesByAvailability() {
        assertThat(Inventory.titlesByAvailability(BOOKS)).isEqualTo(Map.of(
            true, List.of("ラムダの森", "関数合成のレシピ", "はじめてのラムダ式", "型と証明"),
            false, List.of("再帰の庭")));
        assertThat(Inventory.titlesByAvailability(List.of()))
            .isEqualTo(Map.of(true, List.of(), false, List.of()));
    }
    // #endregion

    // #region count-test
    @Test
    @DisplayName("タグごとに本の数を数える")
    void countByTag() {
        assertThat(Inventory.countByTag(BOOKS)).isEqualTo(Map.of(
            "Java", 3L, "入門", 2L, "理論", 2L, "Haskell", 1L, "設計", 1L));
    }
    // #endregion

    // #region stock-value-test
    @Test
    @DisplayName("出版社ごとに在庫の金額を合計する")
    void stockValueByPublisher() {
        assertThat(Inventory.stockValueByPublisher(BOOKS)).isEqualTo(Map.of(
            "青葉書房", 24_400, "山吹社", 5_200, "若草出版", 17_600));
    }
    // #endregion

    // #region tags-by-publisher-test
    @Test
    @DisplayName("出版社ごとに、扱うタグを重複なく集める")
    void tagsByPublisher() {
        assertThat(Inventory.tagsByPublisher(BOOKS)).isEqualTo(Map.of(
            "青葉書房", Set.of("Java", "入門", "設計"),
            "山吹社", Set.of("理論", "Haskell"),
            "若草出版", Set.of("Java", "入門")));
    }
    // #endregion

    // #region expensive-test
    @Test
    @DisplayName("3,000 円以上の書名を出版社ごとに集める。該当がない出版社も残す")
    void expensiveTitlesByPublisher() {
        assertThat(Inventory.expensiveTitlesByPublisher(BOOKS)).isEqualTo(Map.of(
            "青葉書房", List.of("関数合成のレシピ"),
            "山吹社", List.of("再帰の庭", "型と証明"),
            "若草出版", List.of()));
    }
    // #endregion

    // #region price-range-test
    @Test
    @DisplayName("最安値と最高値を同時に求める")
    void priceRange() {
        assertThat(Inventory.priceRange(BOOKS)).contains(new PriceRange(2_200, 5_200));
        assertThat(Inventory.priceRange(List.of())).isEmpty();
    }
    // #endregion
}
