package ch07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region map-test
    @Test
    @DisplayName("遅延した値を、取り出さずに変換する")
    void map() {
        var loaded = new AtomicInteger();
        var count = Exercises.map(Lazy.of(loaded::incrementAndGet), n -> n * 10);
        assertThat(loaded).hasValue(0);

        assertThat(count.get()).isEqualTo(10);
        assertThat(count.get()).isEqualTo(10);
        assertThat(loaded).hasValue(1);
    }
    // #endregion

    // #region collatz-test
    @Test
    @DisplayName("コラッツ数列が 1 になるまでの回数を数える")
    void collatz() {
        assertThat(Exercises.collatz(6).limit(9)).containsExactly(6L, 3L, 10L, 5L, 16L, 8L, 4L, 2L, 1L);
        assertThat(Exercises.stepsToOne(6)).isEqualTo(8);
        assertThat(Exercises.stepsToOne(1)).isZero();
    }
    // #endregion
}
