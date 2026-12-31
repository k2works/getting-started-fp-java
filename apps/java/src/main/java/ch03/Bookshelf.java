package ch03;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public final class Bookshelf {
    private Bookshelf() {}

    // #region by-price-lambda
    public static List<Book> sortByPriceWithLambda(List<Book> books) {
        return books.stream()
            .sorted((left, right) -> Integer.compare(left.price(), right.price()))
            .toList();
    }
    // #endregion

    // #region by-price
    public static List<Book> sortByPrice(List<Book> books) {
        return books.stream()
            .sorted(Comparator.comparingInt(Book::price))
            .toList();
    }
    // #endregion

    // #region by-price-descending
    public static List<Book> sortByPriceDescending(List<Book> books) {
        return books.stream()
            .sorted(Comparator.comparingInt(Book::price).reversed())
            .toList();
    }
    // #endregion

    // #region author-newest
    public static List<Book> sortByAuthorThenNewest(List<Book> books) {
        Comparator<Book> newestFirst = Comparator.comparingInt(Book::year).reversed();

        return books.stream()
            .sorted(Comparator.comparing(Book::author).thenComparing(newestFirst))
            .toList();
    }
    // #endregion

    // #region by-category
    public static Map<String, List<String>> titlesByCategory(List<Book> books) {
        return books.stream()
            .collect(Collectors.groupingBy(
                Book::category,
                Collectors.mapping(Book::title, Collectors.toList())));
    }
    // #endregion

    // #region priciest
    public static Map<String, String> priciestByCategory(List<Book> books) {
        var pricier = BinaryOperator.maxBy(Comparator.comparingInt(Book::price));

        return books.stream()
            .collect(Collectors.toMap(Book::category, book -> book, pricier))
            .entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().title()));
    }
    // #endregion
}
