package ch03;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ManuscriptsTest {

    // #region fixture
    @TempDir
    Path dir;

    @BeforeEach
    void createManuscripts() throws IOException {
        Files.createFile(dir.resolve("ch01.md"));
        Files.createFile(dir.resolve("ch02.md"));
        Files.createFile(dir.resolve("cover.png"));
        Files.createDirectories(dir.resolve("figures/old"));
        Files.createFile(dir.resolve("figures/map.svg"));
        Files.createFile(dir.resolve("figures/old/map.svg"));
    }
    // #endregion

    // #region file-names-test
    @Test
    @DisplayName("直下のファイル名を並べる。ディレクトリは含めない")
    void fileNames() throws IOException {
        assertThat(Manuscripts.fileNames(dir)).containsExactly("ch01.md", "ch02.md", "cover.png");
    }
    // #endregion

    // #region select-test
    @Test
    @DisplayName("条件に合うファイルだけを並べる")
    void select() throws IOException {
        assertThat(Manuscripts.select(dir, path -> path.toString().endsWith(".md")))
            .containsExactly("ch01.md", "ch02.md");
    }
    // #endregion

    // #region one-level-test
    @Test
    @DisplayName("直下のサブディレクトリの中身を、同じ階層に並べる")
    void oneLevelDown() throws IOException {
        assertThat(Manuscripts.oneLevelDown(dir))
            .containsExactly("ch01.md", "ch02.md", "cover.png", "figures/map.svg", "figures/old");
    }
    // #endregion

    // #region watch-test
    @Test
    @DisplayName("操作の後に変わったファイル名を知らせる")
    void changedAfter() throws Exception {
        assertThat(Manuscripts.changedAfter(dir, () -> Files.createFile(dir.resolve("ch03.md"))))
            .contains("ch03.md");
    }
    // #endregion
}
