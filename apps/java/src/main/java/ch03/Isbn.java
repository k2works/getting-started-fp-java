package ch03;

import java.util.stream.IntStream;

public final class Isbn {
    private Isbn() {}

    // #region digits
    public static int[] digits(String isbn) {
        return isbn.chars()
            .filter(Character::isDigit)
            .map(Character::getNumericValue)
            .toArray();
    }
    // #endregion

    // #region valid
    public static boolean isValid(String isbn) {
        var digits = digits(isbn);
        return digits.length == 13
            && IntStream.range(0, digits.length)
                .map(i -> i % 2 == 0 ? digits[i] : digits[i] * 3)
                .sum() % 10 == 0;
    }
    // #endregion
}
