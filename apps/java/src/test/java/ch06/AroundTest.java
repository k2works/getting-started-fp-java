package ch06;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AroundTest {

    // #region around-test
    @Test
    @DisplayName("処理の前後に、開店と閉店を記録する")
    void opened() {
        var log = new ArrayList<String>();

        Around.opened(log, () -> log.add("販売"));

        assertThat(log).containsExactly("開店", "販売", "閉店");
    }

    @Test
    @DisplayName("例外が起きても、閉店を記録する")
    void openedWithException() {
        var log = new ArrayList<String>();

        assertThatThrownBy(() -> Around.opened(log, () -> {
            throw new IllegalStateException("停電");
        })).hasMessage("停電");

        assertThat(log).containsExactly("開店", "閉店");
    }
    // #endregion
}
