package ch13;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingInt;

import ch10.Result;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** 第 13 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region positive
    public static Result<Sale> parsePositive(String line) {
        return SalesParser.parse(line).flatMap(Exercises::positive);
    }

    private static Result<Sale> positive(Sale sale) {
        return sale.quantity() >= 1
            ? Result.success(sale)
            : Result.failure("数量が正しくありません: " + sale.quantity());
    }
    // #endregion

    // #region best-seller
    public static Optional<String> bestSeller(List<Sale> sales) {
        return sales.stream()
            .collect(groupingBy(Sale::title, summingInt(Sale::quantity)))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey);
    }
    // #endregion
}
