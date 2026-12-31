package ch04;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** 第 4 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region average
    public static Map<String, Double> averagePriceByPublisher(List<Book> books) {
        return books.stream()
            .collect(Collectors.groupingBy(Book::publisher, Collectors.averagingInt(Book::price)));
    }
    // #endregion

    // #region titles-by-tag
    public static Map<String, List<String>> titlesByTag(List<Book> books) {
        record Tagged(String tag, String title) {}

        return books.stream()
            .flatMap(book -> book.tags().stream().map(tag -> new Tagged(tag, book.title())))
            .collect(Collectors.groupingBy(
                Tagged::tag,
                Collectors.mapping(Tagged::title, Collectors.toList())));
    }
    // #endregion
}
