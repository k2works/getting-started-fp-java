package ch02;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** 比較のために残す、for 文で書いた版。 */
public final class ImperativeCatalog {
    private ImperativeCatalog() {}

    // #region announce-by-index
    public static void announceByIndex(List<String> titles, Consumer<String> output) {
        for (int i = 0; i < titles.size(); i++) {
            output.accept(titles.get(i));
        }
    }
    // #endregion

    // #region announce-each
    public static void announceEach(List<String> titles, Consumer<String> output) {
        for (String title : titles) {
            output.accept(title);
        }
    }
    // #endregion

    // #region labels
    public static List<String> labels(List<String> titles) {
        var labels = new ArrayList<String>();
        for (String title : titles) {
            labels.add("『" + title + "』");
        }
        return labels;
    }
    // #endregion
}
