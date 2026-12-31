package ch03;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class Manuscripts {
    private Manuscripts() {}

    // #region file-names
    public static List<String> fileNames(Path dir) throws IOException {
        return select(dir, Files::isRegularFile);
    }
    // #endregion

    // #region select
    public static List<String> select(Path dir, Predicate<Path> condition) throws IOException {
        try (Stream<Path> paths = Files.list(dir)) {
            return paths
                .filter(condition)
                .map(path -> path.getFileName().toString())
                .sorted()
                .toList();
        }
    }
    // #endregion

    // #region one-level
    public static List<String> oneLevelDown(Path dir) throws IOException {
        try (Stream<Path> paths = Files.list(dir)) {
            return paths
                .flatMap(path -> Files.isDirectory(path) ? list(path) : Stream.of(path))
                .map(path -> dir.relativize(path).toString())
                .sorted()
                .toList();
        }
    }

    private static Stream<Path> list(Path dir) {
        try {
            return Files.list(dir);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    // #endregion

    // #region watch
    public static List<String> changedAfter(Path dir, Callable<?> action) throws Exception {
        try (var watcher = dir.getFileSystem().newWatchService()) {
            dir.register(watcher,
                StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_MODIFY);
            action.call();

            var key = watcher.poll(10, TimeUnit.SECONDS);
            return key == null
                ? List.of()
                : key.pollEvents().stream()
                    .map(event -> String.valueOf(event.context()))
                    .distinct()
                    .toList();
        }
    }
    // #endregion
}
