package ch02;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public final class Catalog {
    private Catalog() {}

    // #region announce
    public static void announce(List<String> titles, Consumer<String> output) {
        titles.forEach(output);
    }
    // #endregion

    // #region labels
    public static List<String> labels(List<String> titles) {
        return titles.stream()
            .map(title -> "『" + title + "』")
            .toList();
    }
    // #endregion

    // #region lengths
    public static List<Integer> lengths(List<String> titles) {
        return titles.stream()
            .map(String::length)
            .toList();
    }
    // #endregion

    // #region lambda-books
    public static List<String> lambdaBooks(List<String> titles) {
        return titles.stream()
            .filter(title -> title.contains("ラムダ"))
            .toList();
    }
    // #endregion

    // #region skip-header
    public static List<String> skipHeader(List<String> lines) {
        return lines.stream()
            .dropWhile(line -> line.startsWith("#"))
            .toList();
    }
    // #endregion

    // #region new-releases
    public static List<String> newReleases(List<String> lines) {
        return lines.stream()
            .dropWhile(line -> line.startsWith("#"))
            .takeWhile(line -> !line.startsWith("#"))
            .toList();
    }
    // #endregion

    // #region containing
    public static Predicate<String> containing(String keyword) {
        return title -> title.contains(keyword);
    }
    // #endregion

    // #region describe-first
    public static String describeFirst(List<String> titles, String prefix) {
        return titles.stream()
            .filter(title -> title.startsWith(prefix))
            .findFirst()
            .map(title -> "見つかりました: " + title)
            .orElse("該当なし");
    }
    // #endregion

    // #region total-length
    public static int totalLength(List<String> titles) {
        return titles.stream()
            .mapToInt(String::length)
            .sum();
    }
    // #endregion

    // #region longest
    public static Optional<String> longest(List<String> titles) {
        return titles.stream()
            .reduce((best, title) -> title.length() > best.length() ? title : best);
    }
    // #endregion

    // #region join-labels
    public static String joinLabels(List<String> titles) {
        return titles.stream()
            .map(title -> "『" + title + "』")
            .collect(Collectors.joining("、"));
    }
    // #endregion
}
