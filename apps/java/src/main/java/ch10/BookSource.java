package ch10;

// #region source
@FunctionalInterface
public interface BookSource {
    Book find(String isbn) throws LookupException;
}
// #endregion
