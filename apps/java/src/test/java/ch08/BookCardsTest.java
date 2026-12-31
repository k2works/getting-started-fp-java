package ch08;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BookCardsTest {

    // #region greedy-test
    @Test
    @DisplayName("額の大きいカードから選ぶと、最少にならないことがある")
    void greedy() {
        assertThat(BookCards.greedy(700)).isEqualTo(2);
        assertThat(BookCards.greedy(600)).isEqualTo(3);
    }
    // #endregion

    // #region fewest-test
    @Test
    @DisplayName("ちょうどの額になる、最少の枚数を求める")
    void fewest() {
        assertThat(BookCards.fewest(0)).isZero();
        assertThat(BookCards.fewest(700)).isEqualTo(2);
        assertThat(BookCards.fewest(600)).isEqualTo(2);
        assertThatThrownBy(() -> BookCards.fewest(450)).isInstanceOf(IllegalArgumentException.class);
    }
    // #endregion

    // #region count-test
    private final AtomicInteger calls = new AtomicInteger();

    private int counting(int amount) {
        calls.incrementAndGet();
        return BookCards.fewest(amount, this::counting);
    }

    @Test
    @DisplayName("2,000 円の計算で、同じ金額を何度も解いている")
    void countCalls() {
        assertThat(counting(2_000)).isEqualTo(5);
        assertThat(calls).hasValue(20_736);
    }
    // #endregion

    // #region memo-test
    @Test
    @DisplayName("メモ化すると、同じ金額は 1 度しか解かない")
    void memoized() {
        var memo = new Memo<Integer, Integer>((amount, solve) -> {
            calls.incrementAndGet();
            return BookCards.fewest(amount, solve);
        });

        assertThat(memo.apply(2_000)).isEqualTo(5);
        assertThat(calls).hasValue(21);
        assertThat(BookCards.fewestMemoized(50_000)).isEqualTo(125);
    }
    // #endregion

    // #region compute-if-absent-test
    private final Map<Integer, Integer> cache = new HashMap<>();

    private int cached(int amount) {
        return cache.computeIfAbsent(amount, key -> BookCards.fewest(key, this::cached));
    }

    @Test
    @DisplayName("computeIfAbsent の中で、同じマップを変更できない")
    void computeIfAbsentIsNotReentrant() {
        assertThatThrownBy(() -> cached(2_000)).isInstanceOf(ConcurrentModificationException.class);
    }
    // #endregion
}
