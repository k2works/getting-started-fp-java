package ch13;

import java.util.List;
import java.util.function.ToLongFunction;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/** ループ、Stream、並列の所要時間を比べる。結果は環境によって変わる。 */
public final class Benchmark {
    private static final int WARM_UPS = 200;
    private static final int RUNS = 51;

    private Benchmark() {}

    // #region benchmark
    static long medianMicros(ToLongFunction<List<Sale>> work, List<Sale> sales) {
        LongStream.range(0, WARM_UPS).forEach(_ -> work.applyAsLong(sales));
        return LongStream.range(0, RUNS)
            .map(_ -> elapsedNanos(work, sales))
            .sorted()
            .skip(RUNS / 2)
            .findFirst()
            .orElseThrow() / 1_000;
    }

    private static long elapsedNanos(ToLongFunction<List<Sale>> work, List<Sale> sales) {
        var start = System.nanoTime();
        var total = work.applyAsLong(sales);
        var elapsed = System.nanoTime() - start;
        if (total < 0) {
            throw new IllegalStateException("合計が負になりました");
        }
        return elapsed;
    }
    // #endregion

    public static void main(String[] args) {
        System.out.println("コア数: " + Runtime.getRuntime().availableProcessors());
        for (var size : List.of(1_000, 100_000, 5_000_000)) {
            var sales = IntStream.range(0, size)
                .mapToObj(i -> new Sale("店" + i % 10, "本", i % 3, 1_000))
                .toList();
            System.out.printf("%,d 件: ループ %,d、Stream %,d、並列 %,d マイクロ秒%n", size,
                medianMicros(Workloads::loop, sales),
                medianMicros(Workloads::stream, sales),
                medianMicros(Workloads::parallel, sales));
        }
    }
}
