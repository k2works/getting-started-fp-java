package ch07;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public final class Deliveries {
    private Deliveries() {}

    // #region dates
    public static Stream<LocalDate> dates(LocalDate first) {
        return Stream.iterate(0, month -> month + 1).map(first::plusMonths);
    }
    // #endregion

    // #region until
    public static List<LocalDate> until(LocalDate first, LocalDate last) {
        return dates(first)
            .takeWhile(date -> !date.isAfter(last))
            .toList();
    }
    // #endregion

    // #region intervals
    public static Stream<Long> intervals(Stream<LocalDate> dates) {
        return dates
            .gather(Gatherers.windowSliding(2))
            .map(pair -> ChronoUnit.DAYS.between(pair.getFirst(), pair.getLast()));
    }
    // #endregion
}
