package ch10;

import java.util.function.Function;

// #region result
public sealed interface Result<T> {
    record Success<T>(T value) implements Result<T> {}

    record Failure<T>(String reason) implements Result<T> {}

    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    static <T> Result<T> failure(String reason) {
        return new Failure<>(reason);
    }
    // #endregion

    // #region map
    default <R> Result<R> map(Function<? super T, ? extends R> f) {
        return flatMap(value -> success(f.apply(value)));
    }
    // #endregion

    // #region flat-map
    default <R> Result<R> flatMap(Function<? super T, Result<R>> f) {
        return switch (this) {
            case Success<T>(var value) -> f.apply(value);
            case Failure<T>(var reason) -> failure(reason);
        };
    }
    // #endregion
}
