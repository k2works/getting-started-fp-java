package ch07;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DeliveriesTest {

    // #region dates-test
    @Test
    @DisplayName("毎月の配本日を、必要な数だけ取り出す")
    void monthly() {
        var dates = Deliveries.dates(LocalDate.of(2027, 1, 15)).limit(3).toList();

        assertThat(dates).containsExactly(
            LocalDate.of(2027, 1, 15), LocalDate.of(2027, 2, 15), LocalDate.of(2027, 3, 15));
    }
    // #endregion

    // #region end-of-month-test
    @Test
    @DisplayName("31 日に始めた場合、短い月の次は 31 日に戻る")
    void endOfMonth() {
        var dates = Deliveries.dates(LocalDate.of(2027, 1, 31)).limit(4).toList();

        assertThat(dates).containsExactly(
            LocalDate.of(2027, 1, 31), LocalDate.of(2027, 2, 28),
            LocalDate.of(2027, 3, 31), LocalDate.of(2027, 4, 30));
    }
    // #endregion

    // #region until-test
    @Test
    @DisplayName("契約の終わりまでの配本日を求める")
    void untilLastDay() {
        assertThat(Deliveries.until(LocalDate.of(2027, 1, 31), LocalDate.of(2027, 3, 31)))
            .containsExactly(
                LocalDate.of(2027, 1, 31), LocalDate.of(2027, 2, 28), LocalDate.of(2027, 3, 31));
    }
    // #endregion

    // #region reuse-test
    @Test
    @DisplayName("Stream は 1 度しか使えない")
    void streamIsSingleUse() {
        var dates = Deliveries.dates(LocalDate.of(2027, 1, 15));
        dates.limit(3).toList();

        assertThatThrownBy(() -> dates.limit(3)).isInstanceOf(IllegalStateException.class);
    }
    // #endregion

    // #region intervals-test
    @Test
    @DisplayName("無限の配本日から、次の配本までの日数を求める")
    void intervals() {
        var dates = Deliveries.dates(LocalDate.of(2027, 1, 31));

        assertThat(Deliveries.intervals(dates).limit(3)).containsExactly(28L, 31L, 30L);
    }
    // #endregion
}
