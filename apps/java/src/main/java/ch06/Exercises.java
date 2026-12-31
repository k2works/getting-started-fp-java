package ch06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;

/** 第 6 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region total-amount
    public static int totalAmount(Path file) throws IOException {
        try (var lines = Files.lines(file)) {
            return lines
                .map(line -> line.split(","))
                .mapToInt(columns -> Integer.parseInt(columns[1]))
                .sum();
        }
    }
    // #endregion

    // #region try-locked
    public static <T> Optional<T> tryLocked(Lock lock, Supplier<T> action) {
        if (!lock.tryLock()) {
            return Optional.empty();
        }
        try {
            return Optional.of(action.get());
        } finally {
            lock.unlock();
        }
    }
    // #endregion
}
