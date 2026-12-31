package ch05;

import java.util.function.Predicate;

// #region query
public final class Query {
    private final Predicate<Item> condition;

    private Query(Predicate<Item> condition) {
        this.condition = condition;
    }

    static Query all() {
        return new Query(item -> true);
    }

    public Query titled(String keyword) {
        return new Query(condition.and(item -> item.title().contains(keyword)));
    }

    public Query upTo(int price) {
        return new Query(condition.and(item -> item.price() <= price));
    }

    boolean matches(Item item) {
        return condition.test(item);
    }
}
// #endregion
