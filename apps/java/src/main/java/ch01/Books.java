package ch01;

import java.util.List;
import java.util.function.Predicate;

public final class Books {
    private Books() {}

    // #region out-of-stock
    public static boolean hasOutOfStock(List<Book> books) {
        return books.stream().anyMatch(book -> book.stock() == 0);
    }
    // #endregion

    // #region highly-rated
    public static int totalReviewsOfHighlyRated(List<Book> books) {
        return books.stream()
            .filter(book -> book.rating() >= 4.0)
            .mapToInt(Book::reviewCount)
            .sum();
    }
    // #endregion

    // #region total-reviews
    public static int totalReviews(List<Book> books, Predicate<Book> condition) {
        return books.stream()
            .filter(condition)
            .mapToInt(Book::reviewCount)
            .sum();
    }
    // #endregion
}
