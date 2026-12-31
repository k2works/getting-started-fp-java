package ch05;

import java.util.List;
import java.util.function.UnaryOperator;

public final class Search {
    private Search() {}

    // #region search
    public static List<Item> find(List<Item> items, UnaryOperator<Query> build) {
        var query = build.apply(Query.all());
        return items.stream()
            .filter(query::matches)
            .toList();
    }
    // #endregion
}
