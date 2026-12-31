package ch07;

import java.util.function.Function;
import java.util.stream.LongStream;

/** 第 7 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region map
    public static <T, R> Lazy<R> map(Lazy<T> source, Function<? super T, ? extends R> f) {
        return Lazy.of(() -> f.apply(source.get()));
    }
    // #endregion

    // #region collatz
    public static LongStream collatz(long start) {
        return LongStream.iterate(start, n -> n % 2 == 0 ? n / 2 : n * 3 + 1);
    }

    public static long stepsToOne(long start) {
        return collatz(start).takeWhile(n -> n != 1).count();
    }
    // #endregion
}
