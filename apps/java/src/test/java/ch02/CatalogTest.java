package ch02;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CatalogTest {

    // #region fixture
    private static final List<String> TITLES = List.of(
        "ラムダの森",
        "再帰の庭",
        "関数合成のレシピ",
        "はじめてのラムダ式",
        "型と証明");
    // #endregion

    // #region announce-test
    @Test
    @DisplayName("すべての書名を順に渡す")
    void announce() {
        var announced = new ArrayList<String>();

        Catalog.announce(TITLES, announced::add);

        assertThat(announced).isEqualTo(TITLES);
    }
    // #endregion

    @Test
    @DisplayName("どの書き方の反復でも同じ順に渡す")
    void announceVariations() {
        var byIndex = new ArrayList<String>();
        var byForEach = new ArrayList<String>();

        ImperativeCatalog.announceByIndex(TITLES, byIndex::add);
        ImperativeCatalog.announceEach(TITLES, byForEach::add);

        assertThat(byIndex).isEqualTo(TITLES);
        assertThat(byForEach).isEqualTo(TITLES);
    }

    // #region labels-test
    @Test
    @DisplayName("書名を二重カギカッコで囲む")
    void labels() {
        assertThat(Catalog.labels(List.of("ラムダの森", "再帰の庭")))
            .containsExactly("『ラムダの森』", "『再帰の庭』");
        assertThat(ImperativeCatalog.labels(TITLES)).isEqualTo(Catalog.labels(TITLES));
    }

    @Test
    @DisplayName("書名を文字数に変える")
    void lengths() {
        assertThat(Catalog.lengths(TITLES)).containsExactly(5, 4, 8, 9, 4);
    }
    // #endregion

    // #region lambda-books-test
    @Test
    @DisplayName("「ラムダ」を含む書名を選ぶ")
    void lambdaBooks() {
        assertThat(Catalog.lambdaBooks(TITLES)).containsExactly("ラムダの森", "はじめてのラムダ式");
    }
    // #endregion

    // #region lines
    private static final List<String> LINES = List.of(
        "# 冬のカタログ",
        "# 新刊",
        "ラムダの森",
        "再帰の庭",
        "# 在庫限り",
        "型と証明");
    // #endregion

    // #region skip-header-test
    @Test
    @DisplayName("先頭の見出しだけを読み飛ばす")
    void skipHeader() {
        assertThat(Catalog.skipHeader(LINES))
            .containsExactly("ラムダの森", "再帰の庭", "# 在庫限り", "型と証明");
    }
    // #endregion

    // #region new-releases-test
    @Test
    @DisplayName("次の見出しが出るまでの書名を新刊とする")
    void newReleases() {
        assertThat(Catalog.newReleases(LINES)).containsExactly("ラムダの森", "再帰の庭");
    }
    // #endregion

    // #region reuse-test
    @Test
    @DisplayName("同じ条件を、別の店の棚にも使う")
    void reusePredicate() {
        var osaka = List.of("ラムダの森", "型と証明");
        Predicate<String> isLambdaBook = title -> title.contains("ラムダ");

        assertThat(TITLES.stream().filter(isLambdaBook).count()).isEqualTo(2);
        assertThat(osaka.stream().filter(isLambdaBook).count()).isEqualTo(1);
    }
    // #endregion

    // #region containing-test
    @Test
    @DisplayName("キーワードから条件を作る")
    void containing() {
        assertThat(TITLES.stream().filter(Catalog.containing("ラムダ")))
            .containsExactly("ラムダの森", "はじめてのラムダ式");
        assertThat(TITLES.stream().filter(Catalog.containing("再帰")))
            .containsExactly("再帰の庭");
    }
    // #endregion

    // #region describe-first-test
    @Test
    @DisplayName("最初に見つかった書名を知らせる")
    void describeFirst() {
        assertThat(Catalog.describeFirst(TITLES, "再帰")).isEqualTo("見つかりました: 再帰の庭");
    }

    @Test
    @DisplayName("見つからなければ、その旨を知らせる")
    void describeFirstWhenAbsent() {
        assertThat(Catalog.describeFirst(TITLES, "圏論")).isEqualTo("該当なし");
    }
    // #endregion

    // #region total-length-test
    @Test
    @DisplayName("背表紙に印刷する文字数を合計する")
    void totalLength() {
        assertThat(Catalog.totalLength(TITLES)).isEqualTo(30);
    }
    // #endregion

    // #region longest-test
    @Test
    @DisplayName("最も長い書名を 1 つ選ぶ。同じ長さなら先のものを選ぶ")
    void longest() {
        assertThat(Catalog.longest(TITLES)).contains("はじめてのラムダ式");
        assertThat(Catalog.longest(List.of("再帰の庭", "型と証明"))).contains("再帰の庭");
        assertThat(Catalog.longest(List.of())).isEmpty();
    }
    // #endregion

    // #region join-labels-test
    @Test
    @DisplayName("囲んだ書名を読点でつなぐ")
    void joinLabels() {
        assertThat(Catalog.joinLabels(List.of("ラムダの森", "再帰の庭", "型と証明")))
            .isEqualTo("『ラムダの森』、『再帰の庭』、『型と証明』");
        assertThat(Catalog.joinLabels(List.of())).isEmpty();
    }
    // #endregion
}
