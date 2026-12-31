package ch08;

import java.util.List;

public final class Balance {
    private Balance() {}

    // #region recursive
    public static long recursive(List<Integer> amounts) {
        if (amounts.isEmpty()) {
            return 0;
        }
        return amounts.getFirst() + recursive(amounts.subList(1, amounts.size()));
    }
    // #endregion

    // #region tail
    public static long tailRecursive(List<Integer> amounts, int index, long total) {
        if (index == amounts.size()) {
            return total;
        }
        return tailRecursive(amounts, index + 1, total + amounts.get(index));
    }
    // #endregion

    // #region bouncing
    public static long of(List<Integer> amounts) {
        return from(amounts, 0, 0L).run();
    }

    private static Bounce<Long> from(List<Integer> amounts, int index, long total) {
        if (index == amounts.size()) {
            return Bounce.done(total);
        }
        return Bounce.more(() -> from(amounts, index + 1, total + amounts.get(index)));
    }
    // #endregion

    // #region reduce
    public static long reduced(List<Integer> amounts) {
        return amounts.stream().mapToLong(Integer::longValue).sum();
    }
    // #endregion
}
