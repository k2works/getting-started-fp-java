package ch06;

// #region resource-user
@FunctionalInterface
public interface ResourceUser<T, X extends Throwable> {
    void accept(T resource) throws X;
}
// #endregion
