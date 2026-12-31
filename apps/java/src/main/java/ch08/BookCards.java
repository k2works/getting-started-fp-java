package ch08;

import java.util.List;
import java.util.function.Function;

public final class BookCards {
    private BookCards() {}

    // #region values
    static final List<Integer> VALUES = List.of(400, 300, 100);
    // #endregion

    // #region greedy
    public static int greedy(int amount) {
        var count = 0;
        var rest = amount;
        for (var value : VALUES) {
            count += rest / value;
            rest %= value;
        }
        return count;
    }
    // #endregion

    // #region recursive
    public static int fewest(int amount) {
        return fewest(amount, BookCards::fewest);
    }

    static int fewest(int amount, Function<Integer, Integer> solve) {
        if (amount == 0) {
            return 0;
        }
        return VALUES.stream()
            .filter(value -> value <= amount)
            .mapToInt(value -> 1 + solve.apply(amount - value))
            .min()
            .orElseThrow(() -> new IllegalArgumentException("ちょうどにできない金額です"));
    }
    // #endregion

    // #region memoized
    public static int fewestMemoized(int amount) {
        return new Memo<Integer, Integer>(BookCards::fewest).apply(amount);
    }
    // #endregion
}
