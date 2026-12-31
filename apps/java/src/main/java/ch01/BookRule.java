package ch01;

// #region book-rule
@FunctionalInterface
public interface BookRule {
    boolean matches(Book book);
}
// #endregion
