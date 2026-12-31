package ch09;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

/** 第 9 章の演習問題の解答例。 */
public final class Exercises {
    private Exercises() {}

    // #region average
    public record Average(long sum, long count) {
        public static final Average EMPTY = new Average(0, 0);

        public static Average of(int value) {
            return new Average(value, 1);
        }

        public Average merge(Average other) {
            return new Average(sum + other.sum, count + other.count);
        }

        public double value() {
            return count == 0 ? 0 : (double) sum / count;
        }
    }

    public static double averageTotal(List<Quote> quotes) {
        return quotes.parallelStream()
            .map(Quote::total)
            .map(Average::of)
            .reduce(Average.EMPTY, Average::merge)
            .value();
    }
    // #endregion

    // #region cheapest-for-all
    public static Optional<Map.Entry<String, Integer>> cheapestForAll(
            List<String> stores, List<String> titles, BiFunction<String, String, Quote> inquire) {
        return stores.stream()
            .map(store -> titles.stream().map(title -> inquire.apply(store, title)).toList())
            .filter(quotes -> quotes.stream().allMatch(Quote::inStock))
            .map(quotes -> Map.entry(
                quotes.getFirst().store(), quotes.stream().mapToInt(Quote::total).sum()))
            .min(Comparator.comparingInt(Map.Entry::getValue));
    }
    // #endregion
}
