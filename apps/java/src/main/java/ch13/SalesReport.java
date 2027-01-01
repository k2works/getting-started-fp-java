package ch13;

import static java.util.Comparator.comparingInt;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingInt;

import ch10.Result;
import java.util.List;
import java.util.stream.Stream;

// #region report
public record SalesReport(List<StoreTotal> totals, List<String> failures) {
    // #endregion

    // #region from
    public static SalesReport from(List<String> lines) {
        var results = lines.stream().map(SalesParser::parse).toList();
        return new SalesReport(
            totalsByStore(results.stream().flatMap(SalesReport::sale)),
            results.stream().flatMap(SalesReport::failure).toList());
    }

    private static Stream<Sale> sale(Result<Sale> result) {
        return result instanceof Result.Success<Sale>(var sale) ? Stream.of(sale) : Stream.empty();
    }

    private static Stream<String> failure(Result<Sale> result) {
        return result instanceof Result.Failure<Sale>(var reason) ? Stream.of(reason) : Stream.empty();
    }
    // #endregion

    // #region totals
    private static List<StoreTotal> totalsByStore(Stream<Sale> sales) {
        return sales
            .collect(groupingBy(Sale::store, summingInt(Sale::amount)))
            .entrySet().stream()
            .map(entry -> new StoreTotal(entry.getKey(), entry.getValue()))
            .sorted(comparingInt(StoreTotal::amount).reversed().thenComparing(StoreTotal::store))
            .toList();
    }
    // #endregion

    // #region render
    public List<String> render() {
        var total = totals.stream().mapToInt(StoreTotal::amount).sum();
        return Stream.of(
                Stream.of("売上レポート"),
                totals.stream().map(store -> store.store() + ": " + store.amount() + " 円"),
                Stream.of("合計: " + total + " 円", "読めなかった行: " + failures.size()))
            .flatMap(lines -> lines)
            .toList();
    }
    // #endregion
}
