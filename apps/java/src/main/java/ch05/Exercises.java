package ch05;

import java.util.Map;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;

/** 第 5 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region at-least
    public static IntUnaryOperator atLeast(int minimum) {
        return price -> Math.max(minimum, price);
    }
    // #endregion

    // #region from-table
    public static ToIntFunction<String> fromTable(Map<String, Integer> prices, int fallback) {
        return title -> prices.getOrDefault(title, fallback);
    }
    // #endregion
}
