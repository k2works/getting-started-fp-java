package ch13;

import ch10.Result;

public final class SalesParser {
    private SalesParser() {}

    // #region parse
    public static Result<Sale> parse(String line) {
        return columns(line)
            .flatMap(columns -> toSale(columns, line));
    }

    private static Result<String[]> columns(String line) {
        var columns = line.split(",");
        return columns.length == 4
            ? Result.success(columns)
            : Result.failure("列の数が違います: " + line);
    }

    private static Result<Sale> toSale(String[] columns, String line) {
        try {
            return Result.success(new Sale(
                columns[0], columns[1], Integer.parseInt(columns[2]), Integer.parseInt(columns[3])));
        } catch (NumberFormatException e) {
            return Result.failure("数値ではありません: " + line);
        }
    }
    // #endregion
}
