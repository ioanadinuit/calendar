package org.calendar.ortodox.iulian;

import static java.time.temporal.ChronoUnit.DAYS;
import static org.calendar.ortodox.iulian.FastLevel.DAIRY;
import static org.calendar.ortodox.iulian.FastLevel.FAST_DAY;
import static org.calendar.ortodox.iulian.FastLevel.FAST_FREE;
import static org.calendar.ortodox.iulian.FastLevel.FISH;
import static org.calendar.ortodox.iulian.FastLevel.NONE;
import static org.calendar.ortodox.iulian.FastLevel.OIL;
import static org.calendar.ortodox.iulian.FastLevel.STRICT;
import static org.calendar.ortodox.iulian.Paschalion.pascha;
import static org.calendar.ortodox.iulian.Paschalion.weekday;
import static org.calendar.ortodox.iulian.SundayNamer.within;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.MonthDay;
import java.util.Set;

/**
 * Fasting of a day, given as an old-style date.
 * <ul>
 * <li>Monday, Wednesday, Friday: no oil, no fish; oil from Thomas Sunday to Pentecost and in the
 * days after a great feast.</li>
 * <li>Great Lent and the Dormition fast: weekdays no oil and no fish, Saturday and Sunday oil;
 * fish only on the Annunciation (outside Holy Week), on Palm Sunday and on the Transfiguration.</li>
 * <li>Apostles' and Nativity fasts: Mon/Wed/Fri no oil and no fish, Tue/Thu oil, Sat/Sun fish;
 * in the Nativity fast fish only from 21 November to 19 December.</li>
 * <li>A fast that begins on a Saturday or Sunday keeps that first weekend without oil or fish.</li>
 * <li>Outside Great Lent and the Dormition fast, a (†) feast on a fast day brings fish and a
 * red-cross †) feast brings oil.</li>
 * </ul>
 */
public final class FastRule {

    /** Marked †) in the sheet, yet they bring fish on a fast day. */
    private static final Set<MonthDay> FISH_FEASTS = Set.of(
            MonthDay.of(6, 24), MonthDay.of(6, 29), MonthDay.of(8, 15), MonthDay.of(9, 8));
    /** Eves and feasts kept as fast days whatever the weekday. */
    private static final Set<MonthDay> FAST_DAYS = Set.of(
            MonthDay.of(1, 5), MonthDay.of(8, 29), MonthDay.of(9, 14), MonthDay.of(12, 24));
    private static final int MID_PENTECOST = 24;

    public FastLevel levelOf(LocalDate day, Rank rank) {
        long fromPascha = DAYS.between(pascha(day.getYear()), day);
        MonthDay julian = MonthDay.from(day);
        DayOfWeek weekday = weekday(day);
        if (isFastFree(fromPascha, julian)) {
            return isWeeklyFastDay(weekday) ? FAST_FREE : NONE;
        }
        if (fromPascha >= -55 && fromPascha <= -49) {
            return DAIRY;
        }
        if (fromPascha >= -48 && fromPascha <= -1) {
            return greatLent(fromPascha, julian, weekday);
        }
        if (FAST_DAYS.contains(julian)) {
            return FAST_DAY;
        }
        if (opensFastOnWeekend(day)) {
            return STRICT;
        }
        if (within(julian, 8, 1, 8, 14)) {
            return dormitionFast(julian, weekday);
        }
        return eased(ordinaryDay(weekday, fromPascha, julian), julian, rank, fromPascha);
    }

    /** Bright Week, the week after Pentecost, Nativity and Theophany. */
    private boolean isFastFree(long fromPascha, MonthDay julian) {
        return (fromPascha >= 0 && fromPascha <= 6)
                || (fromPascha >= 49 && fromPascha <= 56)
                || julian.equals(MonthDay.of(12, 25))
                || julian.equals(MonthDay.of(1, 6));
    }

    private FastLevel greatLent(long fromPascha, MonthDay julian, DayOfWeek weekday) {
        boolean holyWeek = fromPascha >= -6;
        if (julian.equals(MonthDay.of(3, 25))) {
            return holyWeek ? OIL : FISH;
        }
        if (fromPascha == -7) {
            return FISH;
        }
        return !holyWeek && isWeekend(weekday) ? OIL : STRICT;
    }

    private FastLevel dormitionFast(MonthDay julian, DayOfWeek weekday) {
        if (julian.equals(MonthDay.of(8, 6))) {
            return FISH;
        }
        return isWeekend(weekday) ? OIL : STRICT;
    }

    /**
     * A fast that begins on a Saturday or Sunday does not open with oil or fish: that first
     * weekend is kept strictly. Only the Dormition (1 August) and Nativity (15 November) fasts
     * can begin on a weekend; Great Lent and the Apostles' fast always begin on a Monday.
     */
    private boolean opensFastOnWeekend(LocalDate day) {
        return isOpeningWeekend(day, LocalDate.of(day.getYear(), 8, 1))
                || isOpeningWeekend(day, LocalDate.of(day.getYear(), 11, 15));
    }

    private boolean isOpeningWeekend(LocalDate day, LocalDate fastStart) {
        long sinceStart = DAYS.between(fastStart, day);
        return isWeekend(weekday(fastStart)) && isWeekend(weekday(day))
                && sinceStart >= 0 && sinceStart <= 1;
    }

    /** A day outside Great Lent and the Dormition fast, before any feast eases it. */
    private FastLevel ordinaryDay(DayOfWeek weekday, long fromPascha, MonthDay julian) {
        boolean apostlesFast = fromPascha >= 57 && julian.isBefore(MonthDay.of(6, 29));
        boolean nativityFast = within(julian, 11, 15, 12, 24);
        if (isWeekend(weekday)) {
            boolean fishSeason = apostlesFast || within(julian, 11, 21, 12, 19);
            return fishSeason ? FISH : nativityFast ? OIL : NONE;
        }
        if (!isWeeklyFastDay(weekday)) {
            return apostlesFast || nativityFast ? OIL : NONE;
        }
        boolean pentecostarion = fromPascha >= 7 && fromPascha <= 48;
        return pentecostarion || isAfterGreatFeast(julian) ? OIL : STRICT;
    }

    /**
     * Days after Nativity, Theophany, the Meeting, Sts Peter and Paul (the Synaxis of the Twelve),
     * Dormition, Nativity of the Theotokos and her Entry.
     */
    private boolean isAfterGreatFeast(MonthDay julian) {
        return !julian.isBefore(MonthDay.of(12, 26)) || !julian.isAfter(MonthDay.of(1, 4))
                || within(julian, 1, 7, 1, 14) || within(julian, 2, 3, 2, 9)
                || julian.equals(MonthDay.of(6, 30)) || within(julian, 8, 16, 8, 23)
                || within(julian, 9, 9, 9, 12) || within(julian, 11, 22, 11, 25);
    }

    private FastLevel eased(FastLevel base, MonthDay julian, Rank rank, long fromPascha) {
        if (!base.canBeEased()) {
            return base;
        }
        if (rank == Rank.GREAT || FISH_FEASTS.contains(julian) || fromPascha == MID_PENTECOST) {
            return FISH;
        }
        return rank == Rank.RED ? OIL : base;
    }

    private boolean isWeeklyFastDay(DayOfWeek weekday) {
        return weekday == DayOfWeek.MONDAY || weekday == DayOfWeek.WEDNESDAY || weekday == DayOfWeek.FRIDAY;
    }

    private boolean isWeekend(DayOfWeek weekday) {
        return weekday == DayOfWeek.SATURDAY || weekday == DayOfWeek.SUNDAY;
    }
}
