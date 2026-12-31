package ch05;

import java.util.function.IntUnaryOperator;
import java.util.stream.Stream;

public final class Pricing {
    private Pricing() {}

    // #region apply
    public static int apply(int price, IntUnaryOperator... rules) {
        return Stream.of(rules)
            .reduce(IntUnaryOperator.identity(), IntUnaryOperator::andThen)
            .applyAsInt(price);
    }
    // #endregion

    // #region rules
    public static int memberDiscount(int price) {
        return price * 90 / 100;
    }

    public static IntUnaryOperator coupon(int amount) {
        return price -> Math.max(0, price - amount);
    }
    // #endregion
}
