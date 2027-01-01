package ch12;

import static java.util.Comparator.comparingInt;
import static java.util.stream.Collectors.toMap;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 読みやすく直したコード。 */
public final class Idioms {
    private Idioms() {}

    // #region labels
    public static List<String> labels(List<Book> books) {
        return books.stream()
            .map(Idioms::label)
            .toList();
    }

    static String label(Book book) {
        return book.title() + ratingNote(book.rating()) + stockNote(book.stock());
    }

    static String ratingNote(double rating) {
        return rating >= 4.5 ? "【おすすめ】" : "";
    }

    static String stockNote(int stock) {
        if (stock == 0) {
            return "（入荷待ち）";
        }
        return stock <= 3 ? "（残りわずか）" : "";
    }
    // #endregion

    // #region titles
    public static List<String> titles(List<Book> books) {
        return books.stream()
            .map(Book::title)
            .toList();
    }
    // #endregion

    // #region featured
    public static List<String> featured(List<Book> books) {
        return books.stream()
            .filter(book -> book.stock() > 0)
            .filter(book -> book.rating() >= 4.0)
            .filter(book -> book.price() <= 3_000)
            .sorted(comparingInt(Book::price).reversed())
            .limit(2)
            .map(Book::title)
            .toList();
    }
    // #endregion

    // #region first-in-category
    public static Map<String, String> firstInCategory(List<Book> books) {
        return books.stream()
            .collect(toMap(Book::category, Book::title, (first, _) -> first, LinkedHashMap::new));
    }
    // #endregion

    // #region collect
    public static List<String> inStockTitles(List<Book> books) {
        return books.stream()
            .filter(book -> book.stock() > 0)
            .map(Book::title)
            .toList();
    }
    // #endregion
}
