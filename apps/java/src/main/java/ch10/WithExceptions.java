package ch10;

import java.util.ArrayList;
import java.util.List;

public final class WithExceptions {
    private WithExceptions() {}

    // #region loop
    public static List<String> describe(List<String> isbns, BookSource source) {
        var lines = new ArrayList<String>();
        for (var isbn : isbns) {
            try {
                lines.add(source.find(isbn).title());
            } catch (LookupException e) {
                lines.add("エラー: " + e.getMessage());
            }
        }
        return lines;
    }
    // #endregion

    // #region wrapped
    public static List<String> titles(List<String> isbns, BookSource source) {
        return isbns.stream()
            .map(isbn -> findUnchecked(isbn, source))
            .map(Book::title)
            .toList();
    }

    private static Book findUnchecked(String isbn, BookSource source) {
        try {
            return source.find(isbn);
        } catch (LookupException e) {
            throw new IllegalStateException(e);
        }
    }
    // #endregion
}
