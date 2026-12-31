package ch06;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ExercisesTest {

    @TempDir
    Path dir;

    // #region total-amount-test
    @Test
    @DisplayName("書き出した CSV を読み、売上を合計する")
    void totalAmount() throws IOException {
        var file = dir.resolve("sales.csv");
        Files.writeString(file, "ラムダの森,2800\n型と証明,5200\n");

        assertThat(Exercises.totalAmount(file)).isEqualTo(8_000);
    }
    // #endregion

    // #region try-locked-test
    @Test
    @DisplayName("ロックを取れたときだけ処理し、取れなければ空を返す")
    void tryLocked() throws Exception {
        var lock = new ReentrantLock();

        assertThat(Exercises.tryLocked(lock, () -> "処理した")).contains("処理した");
        assertThat(lock.isLocked()).isFalse();

        lock.lock();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var other = executor.submit(() -> Exercises.tryLocked(lock, () -> "処理した"));
            assertThat(other.get()).isEqualTo(Optional.empty());
        } finally {
            lock.unlock();
        }
    }
    // #endregion
}
