package appendix;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SyntaxTest {

    @Test
    @DisplayName("A.1 Consumer: 受け取って、何も返さない")
    void consumer() {
        // #region consumer
        var printed = new ArrayList<String>();
        Consumer<String> print = title -> printed.add(title);

        print.accept("ラムダの森");

        assertThat(printed).containsExactly("ラムダの森");
        // #endregion
    }

    @Test
    @DisplayName("A.2 Supplier: 受け取らずに、値を返す")
    void supplier() {
        // #region supplier
        Supplier<String> title = () -> "ラムダの森";

        assertThat(title.get()).isEqualTo("ラムダの森");
        // #endregion
    }

    @Test
    @DisplayName("A.3 Predicate: 条件に合うかを返す")
    void predicate() {
        // #region predicate
        Predicate<String> isLong = title -> title.length() > 4;

        assertThat(isLong.test("ラムダの森")).isTrue();
        assertThat(isLong.negate().test("ラムダの森")).isFalse();
        // #endregion
    }

    @Test
    @DisplayName("A.4 Function: 値を別の値に変える")
    void function() {
        // #region function
        Function<String, Integer> length = title -> title.length();

        assertThat(length.apply("ラムダの森")).isEqualTo(5);
        // #endregion
    }

    // #region define
    @FunctionalInterface
    interface Discount {
        int apply(int price);
    }
    // #endregion

    @Test
    @DisplayName("B.1 関数型インタフェースを定義する")
    void define() {
        // #region define-use
        Discount half = price -> price / 2;

        assertThat(half.apply(2_800)).isEqualTo(1_400);
        // #endregion
    }

    @Test
    @DisplayName("B.2〜B.6 引数の書き方")
    void parameters() {
        // #region parameters
        Supplier<String> none = () -> "引数なし";
        IntUnaryOperator typed = (int price) -> price / 2;
        IntUnaryOperator inferred = (price) -> price / 2;
        IntUnaryOperator bare = price -> price / 2;
        BinaryOperator<Integer> two = (price, quantity) -> price * quantity;
        BinaryOperator<Integer> unused = (first, _) -> first;
        // #endregion

        assertThat(none.get()).isEqualTo("引数なし");
        assertThat(Stream.of(typed, inferred, bare).map(half -> half.applyAsInt(2_800))).containsOnly(1_400);
        assertThat(two.apply(2_800, 2)).isEqualTo(5_600);
        assertThat(unused.apply(1, 2)).isEqualTo(1);
    }

    @Test
    @DisplayName("B.7 ふつうの引数とラムダ式を一緒に渡す")
    void mixed() {
        // #region mixed
        var total = Stream.of(2_800, 2_200).reduce(500, (sum, price) -> sum + price);

        assertThat(total).isEqualTo(5_500);
        // #endregion
    }

    @Test
    @DisplayName("B.8〜B.9 変数に入れる、複数の行で書く")
    void storeAndBlock() {
        // #region store
        Predicate<String> isLong = title -> title.length() > 4;
        Function<String, String> label = title -> {
            var mark = isLong.test(title) ? "長い" : "短い";
            return title + "（" + mark + "）";
        };

        assertThat(label.apply("ラムダの森")).isEqualTo("ラムダの森（長い）");
        // #endregion
    }

    // #region return
    static Predicate<String> longerThan(int length) {
        return title -> title.length() > length;
    }
    // #endregion

    @Test
    @DisplayName("B.10〜B.12 ラムダ式を返す、外側の値を捕捉する")
    void returning() {
        // #region return-use
        assertThat(longerThan(4).test("ラムダの森")).isTrue();

        Function<Integer, Predicate<String>> longer = length -> title -> title.length() > length;
        assertThat(longer.apply(4).test("ラムダの森")).isTrue();
        // #endregion
    }

    record Book(String title) {}

    @Test
    @DisplayName("B.13〜B.17 メソッド参照とコンストラクター参照")
    void references() {
        // #region references
        var printed = new ArrayList<String>();

        Function<String, Integer> length = String::length;  // title -> title.length()
        Function<String, Integer> parse = Integer::parseInt;  // text -> Integer.parseInt(text)
        Consumer<String> print = printed::add;  // title -> printed.add(title)
        BinaryOperator<String> join = String::concat;  // (a, b) -> a.concat(b)
        BinaryOperator<Integer> larger = Integer::max;  // (a, b) -> Integer.max(a, b)
        Function<String, Book> create = Book::new;  // title -> new Book(title)
        // #endregion

        print.accept("再帰の庭");
        assertThat(printed).containsExactly("再帰の庭");
        assertThat(length.apply("ラムダの森")).isEqualTo(5);
        assertThat(parse.apply("2800")).isEqualTo(2_800);
        assertThat(join.apply("ラムダ", "の森")).isEqualTo("ラムダの森");
        assertThat(larger.apply(1, 2)).isEqualTo(2);
        assertThat(create.apply("ラムダの森")).isEqualTo(new Book("ラムダの森"));
    }

    @Test
    @DisplayName("B.18 関数を合成する")
    void compose() {
        // #region compose
        IntUnaryOperator discount = price -> price * 90 / 100;
        IntUnaryOperator shipping = price -> price + 500;

        assertThat(discount.andThen(shipping).applyAsInt(1_000)).isEqualTo(1_400);
        assertThat(discount.compose(shipping).applyAsInt(1_000)).isEqualTo(1_350);
        assertThat(List.of(discount, shipping).stream()
            .reduce(IntUnaryOperator.identity(), IntUnaryOperator::andThen).applyAsInt(1_000)).isEqualTo(1_400);
        // #endregion
    }
}
