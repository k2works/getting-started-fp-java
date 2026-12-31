package ch06;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// #region sales-writer
public final class SalesWriter {
    private final BufferedWriter writer;

    private SalesWriter(BufferedWriter writer) {
        this.writer = writer;
    }

    public static void use(Path file, ResourceUser<SalesWriter, IOException> user) throws IOException {
        try (var writer = Files.newBufferedWriter(file)) {
            user.accept(new SalesWriter(writer));
        }
    }

    public void record(Sale sale) throws IOException {
        writer.write(sale.title() + "," + sale.amount() + "\n");
    }
}
// #endregion
