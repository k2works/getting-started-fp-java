package ch10;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public final class Catalog {
    private Catalog() {}

    // #region find
    public static Result<Book> find(String isbn, BookSource source) {
        try {
            return Result.success(source.find(isbn));
        } catch (LookupException e) {
            return Result.failure(e.getMessage());
        }
    }
    // #endregion

    // #region describe
    public static List<String> describe(List<String> isbns, BookSource source) {
        return isbns.stream()
            .map(isbn -> find(isbn, source))
            .map(result -> result.map(Book::title))
            .map(Catalog::toLine)
            .toList();
    }

    private static String toLine(Result<String> title) {
        return switch (title) {
            case Result.Success<String>(var value) -> value;
            case Result.Failure<String>(var reason) -> "エラー: " + reason;
        };
    }
    // #endregion

    // #region validate
    public static Result<String> validate(String input) {
        var isbn = input.replace("-", "");
        return isbn.matches("[0-9]{13}") && checksum(isbn) % 10 == 0
            ? Result.success(isbn)
            : Result.failure("ISBN が正しくありません: " + input);
    }

    private static int checksum(String isbn) {
        return IntStream.range(0, isbn.length())
            .map(i -> Character.digit(isbn.charAt(i), 10) * (i % 2 == 0 ? 1 : 3))
            .sum();
    }
    // #endregion

    // #region chain
    public static Result<String> titleOf(String input, BookSource source) {
        return validate(input)
            .flatMap(isbn -> find(isbn, source))
            .map(Book::title);
    }
    // #endregion

    // #region all
    public static <T> Result<List<T>> all(List<Result<T>> results) {
        var values = new ArrayList<T>();
        for (var result : results) {
            switch (result) {
                case Result.Success<T>(var value) -> values.add(value);
                case Result.Failure<T>(var reason) -> {
                    return Result.failure(reason);
                }
            }
        }
        return Result.success(List.copyOf(values));
    }
    // #endregion
}
