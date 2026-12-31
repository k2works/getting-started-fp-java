package ch05;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CartTest {

    // #region fixture
    private static final List<Item> ITEMS = List.of(
        new Item("ラムダの森", Format.PAPER, 2800),
        new Item("はじめてのラムダ式", Format.EBOOK, 2200),
        new Item("型と証明", Format.PAPER, 5200));
    // #endregion

    @Test
    @DisplayName("形式ごとに別のメソッドで合計する")
    void duplicatedTotals() {
        assertThat(DuplicatedCart.total(ITEMS)).isEqualTo(10_200);
        assertThat(DuplicatedCart.totalOfPaper(ITEMS)).isEqualTo(8_000);
        assertThat(DuplicatedCart.totalOfEbook(ITEMS)).isEqualTo(2_200);
    }

    // #region total-test
    @Test
    @DisplayName("数える対象を渡して合計する")
    void total() {
        assertThat(Cart.total(ITEMS, item -> true)).isEqualTo(10_200);
        assertThat(Cart.total(ITEMS, item -> item.format() == Format.PAPER)).isEqualTo(8_000);
        assertThat(Cart.total(ITEMS, item -> item.format() == Format.EBOOK)).isEqualTo(2_200);
    }
    // #endregion

    // #region search-test
    @Test
    @DisplayName("条件をつなげて商品を探す")
    void search() {
        assertThat(Search.find(ITEMS, query -> query.titled("ラムダ").upTo(2_500)))
            .extracting(Item::title)
            .containsExactly("はじめてのラムダ式");
    }

    @Test
    @DisplayName("条件を付けなければ、すべての商品を返す")
    void searchWithoutConditions() {
        assertThat(Search.find(ITEMS, query -> query)).isEqualTo(ITEMS);
    }
    // #endregion
}
