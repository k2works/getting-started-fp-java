package ch06;

import java.util.concurrent.locks.ReentrantLock;

// #region stock
public final class Stock {
    private final ReentrantLock lock = new ReentrantLock();
    private int remaining;

    public Stock(int initial) {
        remaining = initial;
    }

    public boolean reserve(int quantity) {
        return Locks.withLock(lock, () -> {
            if (quantity < 1) {
                throw new IllegalArgumentException("数量は 1 以上にしてください: " + quantity);
            }
            if (remaining < quantity) {
                return false;
            }
            remaining -= quantity;
            return true;
        });
    }

    public int remaining() {
        return Locks.withLock(lock, () -> remaining);
    }

    boolean isLocked() {
        return lock.isLocked();
    }
}
// #endregion
