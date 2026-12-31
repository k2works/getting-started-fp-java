package ch08;

import java.util.function.Supplier;

// #region bounce
public sealed interface Bounce<T> {
    record Done<T>(T value) implements Bounce<T> {}

    record More<T>(Supplier<Bounce<T>> next) implements Bounce<T> {}

    static <T> Bounce<T> done(T value) {
        return new Done<>(value);
    }

    static <T> Bounce<T> more(Supplier<Bounce<T>> next) {
        return new More<>(next);
    }

    default T run() {
        var current = this;
        while (true) {
            switch (current) {
                case Done<T>(var value) -> {
                    return value;
                }
                case More<T>(var next) -> current = next.get();
            }
        }
    }
}
// #endregion
