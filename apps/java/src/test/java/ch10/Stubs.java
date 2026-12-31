package ch10;

final class Stubs {
    private Stubs() {}

    // #region source
    static final String LAMBDA = "9780000000002";
    static final String RECURSION = "9780000000019";
    static final String UNKNOWN = "9780000000026";
    static final String BUSY = "9780000000033";

    static Book find(String isbn) throws LookupException {
        return switch (isbn) {
            case LAMBDA -> new Book(LAMBDA, "ラムダの森");
            case RECURSION -> new Book(RECURSION, "再帰の庭");
            case BUSY -> throw new LookupException("応答がありません: " + isbn);
            default -> throw new LookupException("見つかりません: " + isbn);
        };
    }
    // #endregion
}
