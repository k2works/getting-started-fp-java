package ch06;

import java.util.List;

public final class Around {
    private Around() {}

    // #region around
    public static void opened(List<String> log, Runnable action) {
        log.add("開店");
        try {
            action.run();
        } finally {
            log.add("閉店");
        }
    }
    // #endregion
}
