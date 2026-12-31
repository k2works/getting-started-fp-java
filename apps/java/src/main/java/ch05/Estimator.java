package ch05;

import java.util.function.ToIntFunction;

// #region estimator
public final class Estimator {
    private final ToIntFunction<String> findPrice;

    public Estimator(ToIntFunction<String> findPrice) {
        this.findPrice = findPrice;
    }

    public int estimate(String title, int quantity) {
        return findPrice.applyAsInt(title) * quantity;
    }
}
// #endregion
