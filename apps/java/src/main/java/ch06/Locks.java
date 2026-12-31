package ch06;

import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;

public final class Locks {
    private Locks() {}

    // #region with-lock
    public static <T> T withLock(Lock lock, Supplier<T> action) {
        lock.lock();
        try {
            return action.get();
        } finally {
            lock.unlock();
        }
    }
    // #endregion
}
