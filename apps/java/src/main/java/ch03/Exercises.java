package ch03;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

/** 第 3 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region category-price
    public static List<Book> sortByCategoryThenPrice(List<Book> books) {
        return books.stream()
            .sorted(Comparator.comparing(Book::category).thenComparing(Book::price))
            .toList();
    }
    // #endregion

    // #region check-digit
    public static int checkDigit(String first12Digits) {
        var digits = Isbn.digits(first12Digits);
        var sum = IntStream.range(0, digits.length)
            .map(i -> i % 2 == 0 ? digits[i] : digits[i] * 3)
            .sum();
        return (10 - sum % 10) % 10;
    }
    // #endregion
}
