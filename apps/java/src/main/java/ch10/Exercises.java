package ch10;

import java.util.function.Function;
import java.util.function.Supplier;

/** 第 10 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region recover
    public static <T> T recover(Result<T> result, Function<String, T> f) {
        return switch (result) {
            case Result.Success<T>(var value) -> value;
            case Result.Failure<T>(var reason) -> f.apply(reason);
        };
    }
    // #endregion

    // #region retry
    public static <T> Result<T> retry(int times, Supplier<Result<T>> action) {
        var result = action.get();
        for (var tried = 1; tried < times && result instanceof Result.Failure<T>; tried++) {
            result = action.get();
        }
        return result;
    }
    // #endregion
}
