package ch08;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region alternates-test
    @Test
    @DisplayName("開店と閉店が、交互に記録されているかを確かめる")
    void alternates() {
        assertThat(Exercises.alternates(List.of())).isTrue();
        assertThat(Exercises.alternates(List.of("開店", "閉店"))).isTrue();
        assertThat(Exercises.alternates(List.of("開店", "開店"))).isFalse();
        assertThat(Exercises.alternates(List.of("開店"))).isFalse();

        var longLog = IntStream.range(0, 1_000_000).mapToObj(i -> i % 2 == 0 ? "開店" : "閉店").toList();
        assertThat(Exercises.alternates(longLog)).isTrue();
    }
    // #endregion

    // #region cards-test
    @Test
    @DisplayName("最少になるカードの組み合わせを求める")
    void cards() {
        assertThat(Exercises.cards(0)).isEmpty();
        assertThat(Exercises.cards(600)).containsExactly(300, 300);
        assertThat(Exercises.cards(2_000)).containsExactly(400, 400, 400, 400, 400);
    }
    // #endregion
}
