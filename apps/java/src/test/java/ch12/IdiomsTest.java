package ch12;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Named.named;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class IdiomsTest {

    // #region books
    private static final List<Book> BOOKS = List.of(
        new Book("ラムダの森", "技術", 2_800, 4.6, 5),
        new Book("再帰の庭", "技術", 2_200, 4.1, 3),
        new Book("遅延の海", "小説", 1_800, 4.5, 0),
        new Book("合成の丘", "小説", 3_200, 4.8, 9),
        new Book("型と証明", "技術", 2_400, 3.9, 4));
    // #endregion

    private static <T> Stream<Named<T>> both(T before, T after) {
        return Stream.of(named("直す前", before), named("直した後", after));
    }

    // #region labels-test
    static Stream<Named<Function<List<Book>, List<String>>>> labels() {
        return both(Before::labels, Idioms::labels);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("本の状態を書名に添える")
    void labels(Function<List<Book>, List<String>> labels) {
        assertThat(labels.apply(BOOKS)).containsExactly(
            "ラムダの森【おすすめ】", "再帰の庭（残りわずか）", "遅延の海【おすすめ】（入荷待ち）",
            "合成の丘【おすすめ】", "型と証明");
    }
    // #endregion

    // #region stock-note-test
    @Test
    @DisplayName("在庫の案内は、0 冊と 3 冊が境目になる")
    void stockNote() {
        assertThat(Idioms.stockNote(0)).isEqualTo("（入荷待ち）");
        assertThat(Idioms.stockNote(1)).isEqualTo("（残りわずか）");
        assertThat(Idioms.stockNote(3)).isEqualTo("（残りわずか）");
        assertThat(Idioms.stockNote(4)).isEmpty();
    }
    // #endregion

    static Stream<Named<Function<List<Book>, List<String>>>> titles() {
        return both(Before::titles, Idioms::titles);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("書名の一覧を返す")
    void titles(Function<List<Book>, List<String>> titles) {
        assertThat(titles.apply(BOOKS.subList(0, 2))).containsExactly("ラムダの森", "再帰の庭");
    }

    // #region featured-test
    static Stream<Named<Function<List<Book>, List<String>>>> featured() {
        return both(Before::featured, Idioms::featured);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("買える高評価の本を、高い順に 2 冊まで選ぶ")
    void featured(Function<List<Book>, List<String>> featured) {
        assertThat(featured.apply(BOOKS)).containsExactly("ラムダの森", "再帰の庭");
        assertThat(featured.apply(List.of(
            new Book("安い本", "技術", 1_000, 4.0, 1),
            new Book("高い本", "技術", 3_000, 4.0, 1),
            new Book("中くらいの本", "技術", 2_000, 4.0, 1)))).containsExactly("高い本", "中くらいの本");
    }
    // #endregion

    // #region filter-count-test
    @Test
    @DisplayName("filter を分けても、条件を調べる回数は変わらない")
    void filterCount() {
        var combined = new ArrayList<String>();
        var separated = new ArrayList<String>();

        BOOKS.stream()
            .filter(book -> inStock(book, combined) && highlyRated(book, combined))
            .toList();
        BOOKS.stream()
            .filter(book -> inStock(book, separated))
            .filter(book -> highlyRated(book, separated))
            .toList();

        assertThat(separated).hasSize(9).isEqualTo(combined);
    }

    private static boolean inStock(Book book, List<String> log) {
        log.add("在庫: " + book.title());
        return book.stock() > 0;
    }

    private static boolean highlyRated(Book book, List<String> log) {
        log.add("評価: " + book.title());
        return book.rating() >= 4.0;
    }
    // #endregion

    // #region first-in-category-test
    static Stream<Named<Function<List<Book>, Map<String, String>>>> firstInCategory() {
        return both(Before::firstInCategory, Idioms::firstInCategory);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("分類ごとに、最初の 1 冊を選ぶ")
    void firstInCategory(Function<List<Book>, Map<String, String>> firstInCategory) {
        assertThat(firstInCategory.apply(BOOKS))
            .containsExactly(Map.entry("技術", "ラムダの森"), Map.entry("小説", "遅延の海"));
    }
    // #endregion

    static Stream<Named<Function<List<Book>, List<String>>>> inStockTitles() {
        return both(Before::inStockTitles, Idioms::inStockTitles);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource
    @DisplayName("在庫のある本の書名を集める")
    void inStockTitles(Function<List<Book>, List<String>> inStockTitles) {
        assertThat(inStockTitles.apply(BOOKS)).containsExactly("ラムダの森", "再帰の庭", "合成の丘", "型と証明");
    }

    // #region peek-test
    @Test
    @DisplayName("結果に影響しない処理は、省かれることがある")
    void skippedSideEffect() {
        var log = new ArrayList<String>();

        var count = BOOKS.stream().peek(book -> log.add(book.title())).count();

        assertThat(count).isEqualTo(5);
        assertThat(log).isEmpty();
    }
    // #endregion

    // #region late-capture-test
    @Test
    @DisplayName("捕捉した配列を後から変えると、結果が変わる")
    void lateCapture() {
        int[] rate = {90};
        var discounted = Stream.of(1_000, 2_000).map(price -> price * rate[0] / 100);

        rate[0] = 50;

        assertThat(discounted.toList()).containsExactly(500, 1_000);
    }
    // #endregion
}
