package ch13;

import static org.assertj.core.api.Assertions.assertThat;

import ch10.Result;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SalesReportTest {

    // #region lines
    private static final List<String> LINES = List.of(
        "駅前店,ラムダの森,2,2800",
        "港町店,再帰の庭,1,2200",
        "港町店,ラムダの森",
        "港町店,合成の丘,2,3200",
        "駅前店,遅延の海,二,1800");
    // #endregion

    // #region parse-test
    @Test
    @DisplayName("1 行を売上に変える")
    void parse() {
        assertThat(SalesParser.parse("駅前店,ラムダの森,2,2800"))
            .isEqualTo(Result.success(new Sale("駅前店", "ラムダの森", 2, 2_800)));
        assertThat(SalesParser.parse("港町店,ラムダの森"))
            .isEqualTo(Result.failure("列の数が違います: 港町店,ラムダの森"));
        assertThat(SalesParser.parse("駅前店,遅延の海,二,1800"))
            .isEqualTo(Result.failure("数値ではありません: 駅前店,遅延の海,二,1800"));
    }
    // #endregion

    // #region summarize-test
    @Test
    @DisplayName("店ごとの売上と、読めなかった行をまとめる")
    void summarize() {
        assertThat(SalesReport.from(LINES)).isEqualTo(new SalesReport(
            List.of(new StoreTotal("港町店", 8_600), new StoreTotal("駅前店", 5_600)),
            List.of("列の数が違います: 港町店,ラムダの森", "数値ではありません: 駅前店,遅延の海,二,1800")));
        assertThat(SalesReport.from(List.of())).isEqualTo(new SalesReport(List.of(), List.of()));
    }
    // #endregion

    // #region tie-test
    @Test
    @DisplayName("売上が同じ店は、名前の順に並べる")
    void tie() {
        assertThat(SalesReport.from(List.of("C 店,型と証明,1,1000", "A 店,型と証明,1,1000")).totals())
            .extracting(StoreTotal::store).containsExactly("A 店", "C 店");
    }
    // #endregion

    // #region render-test
    @Test
    @DisplayName("レポートを文章にする")
    void render() {
        assertThat(SalesReport.from(LINES).render()).containsExactly(
            "売上レポート",
            "港町店: 8600 円",
            "駅前店: 5600 円",
            "合計: 14200 円",
            "読めなかった行: 2");
    }
    // #endregion

    // #region write-test
    @Test
    @DisplayName("ファイルを読み、レポートを書き出す")
    void write(@TempDir Path directory) throws IOException {
        var input = Files.write(directory.resolve("sales.csv"), LINES);
        var output = directory.resolve("report.txt");

        ReportFiles.write(input, output);

        assertThat(Files.readAllLines(output)).startsWith("売上レポート", "港町店: 8600 円").hasSize(5);
    }
    // #endregion
}
