package ch13;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ReportFiles {
    private ReportFiles() {}

    // #region write
    public static void write(Path input, Path output) throws IOException {
        var lines = Files.readAllLines(input);
        var report = SalesReport.from(lines).render();
        Files.write(output, report);
    }
    // #endregion
}
