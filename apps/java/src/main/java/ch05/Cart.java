package ch05;

import java.util.List;
import java.util.function.Predicate;

public final class Cart {
    private Cart() {}

    // #region total
    public static int total(List<Item> items, Predicate<Item> condition) {
        return items.stream()
            .filter(condition)
            .mapToInt(Item::price)
            .sum();
    }
    // #endregion
}
