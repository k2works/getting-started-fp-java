package ch02;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExercisesTest {

    private static final List<String> TITLES = List.of(
        "ラムダの森", "再帰の庭", "関数合成のレシピ", "はじめてのラムダ式", "型と証明");

    // #region short-titles-test
    @Test
    @DisplayName("指定した文字数以下の書名だけを、囲んで並べる")
    void shortTitles() {
        assertThat(Exercises.shortTitles(TITLES, 4)).containsExactly("『再帰の庭』", "『型と証明』");
    }
    // #endregion

    // #region either-test
    @Test
    @DisplayName("2 つのキーワードのどちらかを含む書名を選ぶ")
    void containingEither() {
        assertThat(TITLES.stream().filter(Exercises.containingEither("ラムダ", "再帰")))
            .containsExactly("ラムダの森", "再帰の庭", "はじめてのラムダ式");
    }
    // #endregion
}
