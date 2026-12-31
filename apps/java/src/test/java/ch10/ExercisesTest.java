package ch10;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Iterator;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    // #region recover-test
    @Test
    @DisplayName("失敗したときは、理由から代わりの値を作る")
    void recover() {
        assertThat(Exercises.recover(Result.success("ラムダの森"), reason -> "書名不明")).isEqualTo("ラムダの森");
        assertThat(Exercises.recover(Result.<String>failure("応答がありません"), reason -> "書名不明（" + reason + "）"))
            .isEqualTo("書名不明（応答がありません）");
    }
    // #endregion

    // #region retry-test
    @Test
    @DisplayName("成功するまで、決めた回数だけやり直す")
    void retry() {
        Iterator<Result<String>> responses = List.of(
            Result.<String>failure("1 回目"),
            Result.<String>failure("2 回目"),
            Result.success("ラムダの森"),
            Result.<String>failure("4 回目")).iterator();

        assertThat(Exercises.retry(2, responses::next)).isEqualTo(Result.failure("2 回目"));
        assertThat(Exercises.retry(5, responses::next)).isEqualTo(Result.success("ラムダの森"));
    }
    // #endregion
}
