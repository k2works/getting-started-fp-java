package ch02;

import java.util.List;
import java.util.function.Predicate;

/** 第 2 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region short-titles
    public static List<String> shortTitles(List<String> titles, int maxLength) {
        return titles.stream()
            .filter(title -> title.length() <= maxLength)
            .map(title -> "『" + title + "』")
            .toList();
    }
    // #endregion

    // #region either
    public static Predicate<String> containingEither(String first, String second) {
        return Catalog.containing(first).or(Catalog.containing(second));
    }
    // #endregion
}
