package ch11;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

/** 第 11 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region price-range-before
    public static String priceRangeByLoop(List<Item> items) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (Item item : items) {
            if (item.price() < min) {
                min = item.price();
            }
            if (item.price() > max) {
                max = item.price();
            }
        }
        return min + "〜" + max + " 円";
    }
    // #endregion

    // #region price-range
    public static String priceRange(List<Item> items) {
        var prices = items.stream().mapToInt(Item::price).summaryStatistics();
        return prices.getMin() + "〜" + prices.getMax() + " 円";
    }
    // #endregion

    // #region first-pair
    public static Optional<String> firstPair(List<Item> items, int amount) {
        return IntStream.range(0, items.size()).boxed()
            .flatMap(i -> items.stream()
                .skip(i + 1)
                .filter(second -> items.get(i).price() + second.price() == amount)
                .map(second -> items.get(i).title() + "・" + second.title()))
            .findFirst();
    }
    // #endregion
}
