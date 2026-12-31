package ch07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LazyTest {

    // #region engine
    private final AtomicInteger loaded = new AtomicInteger();

    private List<String> loadRecommendations() {
        loaded.incrementAndGet();
        return List.of("再帰の庭", "型と証明");
    }
    // #endregion

    // #region page-test
    @Test
    @DisplayName("おすすめは、見るまで準備しない。何度見ても準備は 1 回だけ")
    void loadOnce() {
        var page = new BookPage("ラムダの森", Lazy.of(this::loadRecommendations));

        assertThat(page.title()).isEqualTo("ラムダの森");
        assertThat(loaded).hasValue(0);

        assertThat(page.recommendations().get()).containsExactly("再帰の庭", "型と証明");
        assertThat(page.recommendations().get()).containsExactly("再帰の庭", "型と証明");
        assertThat(loaded).hasValue(1);
    }
    // #endregion

    // #region concurrent-test
    @Test
    @DisplayName("100 人が同時に見ても、準備は 1 回だけ")
    void loadOnceConcurrently() throws Exception {
        var recommendations = Lazy.of(this::loadRecommendations);

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var views = IntStream.range(0, 100)
                .mapToObj(i -> executor.submit(recommendations::get))
                .toList();
            for (var view : views) {
                assertThat(view.get()).hasSize(2);
            }
        }
        assertThat(loaded).hasValue(1);
    }
    // #endregion
}
