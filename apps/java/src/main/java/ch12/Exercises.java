package ch12;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/** 第 12 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region stock-value-before
    public static int stockValueBefore(List<Book> books, String category) {
        int[] total = {0};
        books.stream().filter(x -> x.stock() > 0 && x.category().equals(category)).forEach(x -> { int v = x.price() * x.stock(); total[0] += v; });
        return total[0];
    }
    // #endregion

    // #region stock-value
    public static int stockValue(List<Book> books, String category) {
        return books.stream()
            .filter(book -> book.category().equals(category))
            .mapToInt(Exercises::stockValue)
            .sum();
    }

    private static int stockValue(Book book) {
        return book.price() * book.stock();
    }
    // #endregion

    // #region ranking-before
    public static List<String> rankingBefore(List<Book> books) {
        var rank = new AtomicInteger();
        return books.stream()
            .map(book -> rank.incrementAndGet() + " 位 " + book.title())
            .toList();
    }
    // #endregion

    // #region ranking
    public static List<String> ranking(List<Book> books) {
        return IntStream.range(0, books.size())
            .mapToObj(i -> (i + 1) + " 位 " + books.get(i).title())
            .toList();
    }
    // #endregion
}
