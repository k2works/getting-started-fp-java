package ch04;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class Inventory {
    private Inventory() {}

    // #region summary
    public static IntSummaryStatistics priceSummary(List<Book> books) {
        return books.stream()
            .mapToInt(Book::price)
            .summaryStatistics();
    }
    // #endregion

    // #region tags-per-book
    public static List<List<String>> tagsPerBook(List<Book> books) {
        return books.stream()
            .map(Book::tags)
            .toList();
    }
    // #endregion

    // #region all-tags
    public static List<String> allTags(List<Book> books) {
        return books.stream()
            .flatMap(book -> book.tags().stream())
            .distinct()
            .toList();
    }
    // #endregion

    // #region match
    public static boolean allInStock(List<Book> books) {
        return books.stream().allMatch(book -> book.stock() > 0);
    }

    public static boolean anyTagged(List<Book> books, String tag) {
        return books.stream().anyMatch(book -> book.tags().contains(tag));
    }
    // #endregion

    // #region partition
    public static Map<Boolean, List<String>> titlesByAvailability(List<Book> books) {
        return books.stream()
            .collect(Collectors.partitioningBy(
                book -> book.stock() > 0,
                Collectors.mapping(Book::title, Collectors.toList())));
    }
    // #endregion

    // #region count
    public static Map<String, Long> countByTag(List<Book> books) {
        return books.stream()
            .flatMap(book -> book.tags().stream())
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
    // #endregion

    // #region stock-value
    public static Map<String, Integer> stockValueByPublisher(List<Book> books) {
        return books.stream()
            .collect(Collectors.groupingBy(
                Book::publisher,
                Collectors.summingInt(book -> book.price() * book.stock())));
    }
    // #endregion

    // #region tags-by-publisher
    public static Map<String, Set<String>> tagsByPublisher(List<Book> books) {
        return books.stream()
            .collect(Collectors.groupingBy(
                Book::publisher,
                Collectors.flatMapping(book -> book.tags().stream(), Collectors.toSet())));
    }
    // #endregion

    // #region expensive
    public static Map<String, List<String>> expensiveTitlesByPublisher(List<Book> books) {
        return books.stream()
            .collect(Collectors.groupingBy(
                Book::publisher,
                Collectors.filtering(
                    book -> book.price() >= 3_000,
                    Collectors.mapping(Book::title, Collectors.toList()))));
    }
    // #endregion

    // #region price-range
    public static Optional<PriceRange> priceRange(List<Book> books) {
        return books.stream()
            .map(Book::price)
            .collect(Collectors.teeing(
                Collectors.minBy(Integer::compare),
                Collectors.maxBy(Integer::compare),
                (lowest, highest) -> lowest.flatMap(low ->
                    highest.map(high -> new PriceRange(low, high)))));
    }
    // #endregion
}
