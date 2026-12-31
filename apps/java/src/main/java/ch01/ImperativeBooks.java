package ch01;

import java.util.List;

/** 関数型スタイルへ書き換える前の、for 文による実装。 */
public final class ImperativeBooks {
    private ImperativeBooks() {}

    // #region out-of-stock
    public static boolean hasOutOfStock(List<Book> books) {
        boolean found = false;
        for (Book book : books) {
            if (book.stock() == 0) {
                found = true;
                break;
            }
        }
        return found;
    }
    // #endregion

    // #region highly-rated
    public static int totalReviewsOfHighlyRated(List<Book> books) {
        int total = 0;
        for (Book book : books) {
            if (book.rating() >= 4.0) {
                total += book.reviewCount();
            }
        }
        return total;
    }
    // #endregion
}
