package ch10;

// #region exception
public final class LookupException extends Exception {
    private static final long serialVersionUID = 1L;

    public LookupException(String message) {
        super(message);
    }
}
// #endregion
