package ch07;

import java.util.function.BooleanSupplier;

public final class Shipping {
    private Shipping() {}

    // #region eager
    public static boolean canShipEagerly(boolean inStock, boolean deliverable) {
        return inStock && deliverable;
    }
    // #endregion

    // #region lazy
    public static boolean canShip(BooleanSupplier inStock, BooleanSupplier deliverable) {
        return inStock.getAsBoolean() && deliverable.getAsBoolean();
    }
    // #endregion
}
