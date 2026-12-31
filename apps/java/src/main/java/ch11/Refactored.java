package ch11;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingInt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** 関数型スタイルに書き換えたコード。 */
public final class Refactored {
    private Refactored() {}

    // #region winners
    public static int countWinners(int members) {
        return (int) IntStream.rangeClosed(1, members)
            .filter(number -> number % 7 == 0)
            .count();
    }
    // #endregion

    // #region sale-days
    public static List<Integer> saleDays(int first, int last) {
        return IntStream.iterate(first, day -> day <= last, day -> day + 14)
            .boxed()
            .toList();
    }
    // #endregion

    // #region weeks
    public static int weeksUntil(int budget, int price) {
        return (int) IntStream.iterate(price, current -> current * 90 / 100)
            .takeWhile(current -> current > budget)
            .count();
    }
    // #endregion

    // #region recommended
    public static List<String> recommended(List<Item> items) {
        return items.stream()
            .filter(Item::inStock)
            .map(Item::title)
            .limit(3)
            .toList();
    }
    // #endregion

    // #region shippable
    public static boolean canShipTogether(List<Item> items) {
        return items.stream().allMatch(Item::inStock);
    }
    // #endregion

    // #region count-sales
    public static int countSales(Path file, String title) throws IOException {
        try (var lines = Files.lines(file)) {
            return (int) lines
                .map(line -> line.split(","))
                .filter(columns -> columns[1].equals(title))
                .count();
        }
    }
    // #endregion

    // #region totals
    public static Map<String, Integer> totalsByStore(List<Sale> sales) {
        return sales.stream()
            .collect(groupingBy(Sale::store, TreeMap::new, summingInt(Sale::amount)));
    }
    // #endregion

    // #region pairs
    public static List<String> pairs(List<Item> items, int amount) {
        return IntStream.range(0, items.size()).boxed()
            .flatMap(i -> partners(items, i, amount))
            .toList();
    }

    private static Stream<String> partners(List<Item> items, int index, int amount) {
        var first = items.get(index);
        return items.stream()
            .skip(index + 1)
            .filter(second -> first.price() + second.price() == amount)
            .map(second -> first.title() + "・" + second.title());
    }
    // #endregion
}
