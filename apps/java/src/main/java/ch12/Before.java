package ch12;

import static java.util.stream.Collectors.toMap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 動くが読みにくいコード。 */
public final class Before {
    private Before() {}

    // #region labels
    public static List<String> labels(List<Book> books) {
        return books.stream()
            .map(book -> {
                String label = book.title();
                if (book.rating() >= 4.5) {
                    label += "【おすすめ】";
                }
                if (book.stock() == 0) {
                    label += "（入荷待ち）";
                } else if (book.stock() <= 3) {
                    label += "（残りわずか）";
                }
                return label;
            })
            .toList();
    }
    // #endregion

    // #region titles
    public static List<String> titles(List<Book> books) {
        return books.stream()
            .map(book -> book.title())
            .toList();
    }
    // #endregion

    // #region featured
    public static List<String> featured(List<Book> books) {
        return books.stream().filter(b -> b.stock() > 0 && b.rating() >= 4.0 && b.price() <= 3_000).sorted((a, b) -> b.price() - a.price()).limit(2).map(b -> b.title()).toList();
    }
    // #endregion

    // #region first-in-category
    public static Map<String, String> firstInCategory(List<Book> books) {
        return books.stream()
            .collect(toMap(b -> b.category(), b -> b.title(), (a, b) -> a, () -> new LinkedHashMap<>()));
    }
    // #endregion

    // #region collect-by-side-effect
    public static List<String> inStockTitles(List<Book> books) {
        List<String> titles = new ArrayList<>();
        books.stream()
            .filter(book -> book.stock() > 0)
            .forEach(book -> titles.add(book.title()));
        return titles;
    }
    // #endregion
}
