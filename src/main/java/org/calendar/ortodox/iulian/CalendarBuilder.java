package org.calendar.ortodox.iulian;

import static java.time.temporal.ChronoUnit.DAYS;
import static org.calendar.ortodox.iulian.Paschalion.pascha;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.ArrayList;
import java.util.List;

/** Builds every day of an old-style year: 1 January to 31 December on the Julian calendar. */
public final class CalendarBuilder {

    private final FastRule fastRule = new FastRule();

    public List<CalendarDay> build(int julianYear) {
        SaintsSheet saints = new SaintsSheet(julianYear);
        SundayNamer sundays = new SundayNamer(julianYear);
        List<CalendarDay> days = new ArrayList<>();
        LocalDate julian = LocalDate.of(julianYear, 1, 1);
        while (julian.getYear() == julianYear) {
            days.add(buildDay(julian, saints.on(julian), sundays));
            julian = julian.plusDays(1);
        }
        return days;
    }

    private CalendarDay buildDay(LocalDate julian, SaintsSheet.Entry entry, SundayNamer sundays) {
        List<String> notes = new ArrayList<>();
        Rank rank = entry.rank();
        int fromPascha = (int) DAYS.between(pascha(julian.getYear()), julian);
        MovableFeasts.Feast movable = MovableFeasts.BY_DAYS_FROM_PASCHA.get(fromPascha);
        if (movable != null) {
            if (!movable.name().isEmpty()) {
                notes.add(movable.name());
            }
            rank = movable.rank().compareTo(rank) > 0 ? movable.rank() : rank;
        }
        String opening = MovableFeasts.FAST_OPENINGS.get(MonthDay.from(julian));
        if (opening != null) {
            notes.add(opening);
        }
        return new CalendarDay(julian, Paschalion.weekday(julian), Paschalion.civil(julian), rank,
                sundays.sundayOn(julian), notes, entry.names(), fastRule.levelOf(julian, rank));
    }
}
