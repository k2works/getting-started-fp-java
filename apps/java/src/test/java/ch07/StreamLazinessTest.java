package ch07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StreamLazinessTest {

    // #region steps
    private final List<String> log = new ArrayList<>();

    private boolean isAffordable(int price) {
        log.add("確認 " + price);
        return price <= 3_000;
    }

    private int withTax(int price) {
        log.add("税込 " + price);
        return price * 110 / 100;
    }
    // #endregion

    // #region first-test
    @Test
    @DisplayName("必要な要素だけを、1 つずつ最後まで処理する")
    void processesOnlyWhatIsNeeded() {
        var first = Stream.of(5_200, 2_800, 2_200, 1_800)
            .filter(this::isAffordable)
            .map(this::withTax)
            .findFirst();

        assertThat(first).contains(3_080);
        assertThat(log).containsExactly("確認 5200", "確認 2800", "税込 2800");
    }
    // #endregion

    // #region no-terminal-test
    @Test
    @DisplayName("終端操作を呼ぶまで、何も実行しない")
    void nothingWithoutTerminalOperation() {
        var affordable = Stream.of(5_200, 2_800).filter(this::isAffordable);
        assertThat(log).isEmpty();

        affordable.toList();
        assertThat(log).containsExactly("確認 5200", "確認 2800");
    }
    // #endregion

    // #region sorted-test
    @Test
    @DisplayName("並べ替えを挟むと、すべての要素を確認する")
    void sortedNeedsEverything() {
        var cheapest = Stream.of(5_200, 2_800, 2_200, 1_800)
            .filter(this::isAffordable)
            .sorted()
            .map(this::withTax)
            .findFirst();

        assertThat(cheapest).contains(1_980);
        assertThat(log).containsExactly(
            "確認 5200", "確認 2800", "確認 2200", "確認 1800", "税込 1800");
    }
    // #endregion
}
