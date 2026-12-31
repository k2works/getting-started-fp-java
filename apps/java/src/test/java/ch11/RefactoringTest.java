package ch11;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Named.named;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class RefactoringTest {

    // #region both
    private static <T> Stream<Named<T>> both(T before, T after) {
        return Stream.of(named("書き換え前", before), named("書き換え後", after));
    }
    // #endregion

    // #region winners-test
    static Stream<Named<IntUnaryOperator>> countWinners() {
        return both(Legacy::countWinners, Refactored::countWinners);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("会員番号が 7 で割り切れる当選者を数える")
    void countWinners(IntUnaryOperator countWinners) {
        assertThat(countWinners.applyAsInt(0)).isZero();
        assertThat(countWinners.applyAsInt(6)).isZero();
        assertThat(countWinners.applyAsInt(7)).isEqualTo(1);
        assertThat(countWinners.applyAsInt(100)).isEqualTo(14);
    }
    // #endregion

    // #region sale-days-test
    static Stream<Named<BiFunction<Integer, Integer, List<Integer>>>> saleDays() {
        return both(Legacy::saleDays, Refactored::saleDays);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("2 週間おきのセールの日を求める")
    void saleDays(BiFunction<Integer, Integer, List<Integer>> saleDays) {
        assertThat(saleDays.apply(3, 31)).containsExactly(3, 17, 31);
        assertThat(saleDays.apply(3, 30)).containsExactly(3, 17);
        assertThat(saleDays.apply(3, 2)).isEmpty();
    }
    // #endregion

    // #region weeks-test
    static Stream<Named<IntBinaryOperator>> weeksUntil() {
        return both(Legacy::weeksUntil, Refactored::weeksUntil);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("毎週 1 割ずつ値下がりする本が、予算に収まる週を求める")
    void weeksUntil(IntBinaryOperator weeksUntil) {
        assertThat(weeksUntil.applyAsInt(2_800, 2_800)).isZero();
        assertThat(weeksUntil.applyAsInt(2_520, 2_800)).isEqualTo(1);
        assertThat(weeksUntil.applyAsInt(2_000, 2_800)).isEqualTo(4);
    }
    // #endregion

    // #region items
    private static final List<Item> ITEMS = List.of(
        new Item("ラムダの森", 2_800, true),
        new Item("型と証明", 5_200, false),
        new Item("再帰の庭", 2_200, true),
        new Item("遅延の海", 1_800, true),
        new Item("合成の丘", 3_200, true));
    // #endregion

    // #region recommended-test
    static Stream<Named<Function<List<Item>, List<String>>>> recommended() {
        return both(Legacy::recommended, Refactored::recommended);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("在庫のある本を、先頭から 3 冊まですすめる")
    void recommended(Function<List<Item>, List<String>> recommended) {
        assertThat(recommended.apply(ITEMS)).containsExactly("ラムダの森", "再帰の庭", "遅延の海");
        assertThat(recommended.apply(ITEMS.subList(0, 2))).containsExactly("ラムダの森");
        assertThat(recommended.apply(List.of())).isEmpty();
    }
    // #endregion

    // #region shippable-test
    static Stream<Named<Predicate<List<Item>>>> canShipTogether() {
        return both(Legacy::canShipTogether, Refactored::canShipTogether);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("すべての本に在庫があれば、まとめて発送できる")
    void canShipTogether(Predicate<List<Item>> canShipTogether) {
        assertThat(canShipTogether.test(ITEMS)).isFalse();
        assertThat(canShipTogether.test(ITEMS.subList(2, 5))).isTrue();
        assertThat(canShipTogether.test(List.of())).isTrue();
    }
    // #endregion

    // #region count-sales-test
    @FunctionalInterface
    interface CountSales {
        int apply(Path file, String title) throws IOException;
    }

    static Stream<Named<CountSales>> countSales() {
        return both(Legacy::countSales, Refactored::countSales);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("売上のファイルから、本の売れた回数を数える")
    void countSales(CountSales countSales, @TempDir Path directory) throws IOException {
        var file = Files.write(directory.resolve("sales.csv"), List.of(
            "駅前店,ラムダの森,2800", "港町店,再帰の庭,2200", "港町店,ラムダの森,2800"));

        assertThat(countSales.apply(file, "ラムダの森")).isEqualTo(2);
        assertThat(countSales.apply(file, "型と証明")).isZero();
    }
    // #endregion

    // #region totals-test
    static Stream<Named<Function<List<Sale>, Map<String, Integer>>>> totalsByStore() {
        return both(Legacy::totalsByStore, Refactored::totalsByStore);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("店ごとの売上を合計する")
    void totalsByStore(Function<List<Sale>, Map<String, Integer>> totalsByStore) {
        var sales = List.of(
            new Sale("駅前店", "ラムダの森", 2_800),
            new Sale("港町店", "再帰の庭", 2_200),
            new Sale("港町店", "ラムダの森", 2_800));

        assertThat(totalsByStore.apply(sales))
            .containsExactlyInAnyOrderEntriesOf(Map.of("駅前店", 2_800, "港町店", 5_000));
        assertThat(totalsByStore.apply(List.of())).isEmpty();
    }
    // #endregion

    // #region pairs-test
    static Stream<Named<BiFunction<List<Item>, Integer, List<String>>>> pairs() {
        return both(Legacy::pairs, Refactored::pairs);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("ちょうど 5,000 円になる 2 冊の組を探す")
    void pairs(BiFunction<List<Item>, Integer, List<String>> pairs) {
        assertThat(pairs.apply(ITEMS, 5_000)).containsExactly("ラムダの森・再帰の庭", "遅延の海・合成の丘");
        assertThat(pairs.apply(ITEMS, 5_600)).isEmpty();
    }
    // #endregion
}
