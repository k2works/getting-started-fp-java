package ch06;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class SalesFiles {
    private SalesFiles() {}

    // #region write-with-finally
    public static void writeWithFinally(Path file, List<Sale> sales) throws IOException {
        BufferedWriter writer = Files.newBufferedWriter(file);
        try {
            for (Sale sale : sales) {
                writer.write(sale.title() + "," + sale.amount() + "\n");
            }
        } finally {
            writer.close();
        }
    }
    // #endregion

    // #region write
    public static void write(Path file, List<Sale> sales) throws IOException {
        try (var writer = Files.newBufferedWriter(file)) {
            for (var sale : sales) {
                writer.write(sale.title() + "," + sale.amount() + "\n");
            }
        }
    }
    // #endregion
}
