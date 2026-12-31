package ch09;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public final class Shopping {
    private Shopping() {}

    // #region imperative
    public static Optional<Quote> cheapestByLoop(List<String> stores, Function<String, Quote> inquire) {
        Quote best = null;
        for (var store : stores) {
            var quote = inquire.apply(store);
            if (quote.inStock()) {
                if (best == null || quote.total() < best.total()) {
                    best = quote;
                }
            }
        }
        return Optional.ofNullable(best);
    }
    // #endregion

    // #region cheapest
    public static Optional<Quote> cheapest(List<String> stores, Function<String, Quote> inquire) {
        return pick(stores.stream().map(inquire));
    }

    private static Optional<Quote> pick(Stream<Quote> quotes) {
        return quotes.filter(Quote::inStock).reduce(Shopping::cheaper);
    }

    static Quote cheaper(Quote left, Quote right) {
        return right.total() < left.total() ? right : left;
    }
    // #endregion

    // #region parallel
    public static Optional<Quote> cheapestInParallel(List<String> stores, Function<String, Quote> inquire) {
        return pick(stores.parallelStream().map(inquire));
    }
    // #endregion

    // #region concurrent
    public static Optional<Quote> cheapestConcurrently(
            List<String> stores, Function<String, Quote> inquire, int limit) {
        return pick(stores.stream().gather(Gatherers.mapConcurrent(limit, inquire)));
    }
    // #endregion
}
