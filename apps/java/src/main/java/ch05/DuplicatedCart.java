package ch05;

import java.util.List;

/** 比較のために残す、集計と条件が混ざった版。 */
public final class DuplicatedCart {
    private DuplicatedCart() {}

    // #region duplicated
    public static int total(List<Item> items) {
        return items.stream().mapToInt(Item::price).sum();
    }

    public static int totalOfPaper(List<Item> items) {
        return items.stream()
            .filter(item -> item.format() == Format.PAPER)
            .mapToInt(Item::price)
            .sum();
    }

    public static int totalOfEbook(List<Item> items) {
        return items.stream()
            .filter(item -> item.format() == Format.EBOOK)
            .mapToInt(Item::price)
            .sum();
    }
    // #endregion
}
