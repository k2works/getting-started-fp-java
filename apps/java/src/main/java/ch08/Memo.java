package ch08;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

// #region memo
public final class Memo<T, R> implements Function<T, R> {
    private final Map<T, R> results = new HashMap<>();
    private final BiFunction<T, Function<T, R>, R> rule;

    public Memo(BiFunction<T, Function<T, R>, R> rule) {
        this.rule = rule;
    }

    @Override
    public R apply(T input) {
        var known = results.get(input);
        if (known != null) {
            return known;
        }
        var result = rule.apply(input, this);
        results.put(input, result);
        return result;
    }
}
// #endregion
