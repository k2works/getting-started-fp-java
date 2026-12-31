package ch08;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/** 第 8 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region alternates
    public static boolean alternates(List<String> log) {
        return expectOpen(log, 0).run();
    }

    private static Bounce<Boolean> expectOpen(List<String> log, int index) {
        if (index == log.size()) {
            return Bounce.done(true);
        }
        return log.get(index).equals("開店")
            ? Bounce.more(() -> expectClose(log, index + 1))
            : Bounce.done(false);
    }

    private static Bounce<Boolean> expectClose(List<String> log, int index) {
        return index < log.size() && log.get(index).equals("閉店")
            ? Bounce.more(() -> expectOpen(log, index + 1))
            : Bounce.done(false);
    }
    // #endregion

    // #region cards
    public static List<Integer> cards(int amount) {
        return new Memo<Integer, List<Integer>>((rest, solve) ->
            rest == 0
                ? List.of()
                : BookCards.VALUES.stream()
                    .filter(value -> value <= rest)
                    .map(value -> prepend(value, solve.apply(rest - value)))
                    .min(Comparator.comparingInt(List::size))
                    .orElseThrow(() -> new IllegalArgumentException("ちょうどにできない金額です"))
        ).apply(amount);
    }

    private static List<Integer> prepend(int first, List<Integer> rest) {
        return Stream.concat(Stream.of(first), rest.stream()).toList();
    }
    // #endregion
}
