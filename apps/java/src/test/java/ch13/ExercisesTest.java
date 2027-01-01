package ch13;

import static org.assertj.core.api.Assertions.assertThat;

import ch10.Result;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region positive-test
    @Test
    @DisplayName("数量が 1 より小さい行は、読めなかった行にする")
    void parsePositive() {
        assertThat(Exercises.parsePositive("駅前店,ラムダの森,1,2800"))
            .isEqualTo(Result.success(new Sale("駅前店", "ラムダの森", 1, 2_800)));
        assertThat(Exercises.parsePositive("駅前店,ラムダの森,0,2800"))
            .isEqualTo(Result.failure("数量が正しくありません: 0"));
        assertThat(Exercises.parsePositive("駅前店,ラムダの森"))
            .isEqualTo(Result.failure("列の数が違います: 駅前店,ラムダの森"));
    }
    // #endregion

    // #region best-seller-test
    @Test
    @DisplayName("いちばん多く売れた本を求める")
    void bestSeller() {
        assertThat(Exercises.bestSeller(List.of(
            new Sale("駅前店", "ラムダの森", 2, 2_800),
            new Sale("港町店", "合成の丘", 3, 3_200),
            new Sale("港町店", "ラムダの森", 2, 2_800)))).contains("ラムダの森");
        assertThat(Exercises.bestSeller(List.of())).isEmpty();
    }
    // #endregion
}
