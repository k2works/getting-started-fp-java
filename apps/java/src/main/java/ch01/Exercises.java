package ch01;

import java.util.List;
import java.util.function.Predicate;

/** 第 1 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region titles
    public static List<String> titlesOfHighlyRated(List<Book> books) {
        return books.stream()
            .filter(book -> book.rating() >= 4.0)
            .map(Book::title)
            .toList();
    }
    // #endregion

    // #region except
    public static int totalReviewsExcept(List<Book> books, Predicate<Book> condition) {
        return Books.totalReviews(books, condition.negate());
    }
    // #endregion
}
