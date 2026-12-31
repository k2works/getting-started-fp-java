package ch07;

import java.util.function.Supplier;

// #region lazy
public final class Lazy<T> implements Supplier<T> {
    private Supplier<? extends T> initializer;
    private T value;

    private Lazy(Supplier<? extends T> initializer) {
        this.initializer = initializer;
    }

    public static <T> Lazy<T> of(Supplier<? extends T> initializer) {
        return new Lazy<>(initializer);
    }

    @Override
    public synchronized T get() {
        if (initializer != null) {
            value = initializer.get();
            initializer = null;
        }
        return value;
    }
}
// #endregion
