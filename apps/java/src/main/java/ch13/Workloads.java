package ch13;

import java.util.List;

/** 計測の対象。3 つとも同じ合計を返す。 */
public final class Workloads {
    private Workloads() {}

    // #region workloads
    public static long loop(List<Sale> sales) {
        long total = 0;
        for (var sale : sales) {
            if (sale.quantity() > 0) {
                total += sale.amount();
            }
        }
        return total;
    }

    public static long stream(List<Sale> sales) {
        return sales.stream()
            .filter(sale -> sale.quantity() > 0)
            .mapToLong(Sale::amount)
            .sum();
    }

    public static long parallel(List<Sale> sales) {
        return sales.parallelStream()
            .filter(sale -> sale.quantity() > 0)
            .mapToLong(Sale::amount)
            .sum();
    }
    // #endregion
}
