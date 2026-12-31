package ch06;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SalesWriterTest {

    @TempDir
    Path dir;

    // #region forget-test
    @Test
    @DisplayName("閉じ忘れると、書いたはずの内容が届かない")
    void forgetToClose() throws IOException {
        var destination = new StringWriter();
        var writer = new BufferedWriter(destination);

        writer.write("ラムダの森,2800\n");

        assertThat(destination.toString()).isEmpty();
        writer.close();
        assertThat(destination.toString()).isEqualTo("ラムダの森,2800\n");
    }
    // #endregion

    // #region sales
    private static final List<Sale> SALES = List.of(
        new Sale("ラムダの森", 2800),
        new Sale("型と証明", 5200));
    // #endregion

    // #region write-test
    @Test
    @DisplayName("売上を 1 行ずつ書き出す")
    void writeSales() throws IOException {
        var file = dir.resolve("sales.csv");

        SalesFiles.write(file, SALES);

        assertThat(Files.readAllLines(file)).containsExactly("ラムダの森,2800", "型と証明,5200");
    }
    // #endregion

    @Test
    @DisplayName("finally で閉じる版も同じ内容を書き出す")
    void writeSalesWithFinally() throws IOException {
        var file = dir.resolve("sales.csv");

        SalesFiles.writeWithFinally(file, SALES);

        assertThat(Files.readAllLines(file)).containsExactly("ラムダの森,2800", "型と証明,5200");
    }

    // #region use-test
    @Test
    @DisplayName("使い方だけを渡して書き出す")
    void use() throws IOException {
        var file = dir.resolve("sales.csv");

        SalesWriter.use(file, writer -> {
            writer.record(new Sale("ラムダの森", 2800));
            writer.record(new Sale("型と証明", 5200));
        });

        assertThat(Files.readAllLines(file)).containsExactly("ラムダの森,2800", "型と証明,5200");
    }
    // #endregion

    // #region use-exception-test
    @Test
    @DisplayName("途中で例外が起きても、それまでの内容は書き出されている")
    void useWithException() throws IOException {
        var file = dir.resolve("sales.csv");

        assertThatThrownBy(() -> SalesWriter.use(file, writer -> {
            writer.record(new Sale("ラムダの森", 2800));
            throw new IllegalStateException("集計の失敗");
        })).isInstanceOf(IllegalStateException.class).hasMessage("集計の失敗");

        assertThat(Files.readAllLines(file)).containsExactly("ラムダの森,2800");
    }
    // #endregion
}
