package org.calendar.ortodox.iulian;

import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Old-style (Julian) dates and paschalion. Every date in the calculations is an old-style date,
 * held in a LocalDate as its year, month and day; valid for 1901-2099, where the old-style
 * leap years are the years LocalDate itself counts as leap.
 */
public final class Paschalion {

    /** Days the civil calendar runs ahead of the old style, 1901-2099. */
    private static final int CIVIL_OFFSET_DAYS = 13;

    private Paschalion() {
    }

    /** Old-style date of Pascha in the given year. */
    public static LocalDate pascha(int year) {
        int a = year % 4;
        int b = year % 7;
        int c = year % 19;
        int d = (19 * c + 15) % 30;
        int e = (2 * a + 4 * b - d + 34) % 7;
        int month = (d + e + 114) / 31;
        int day = (d + e + 114) % 31 + 1;
        return LocalDate.of(year, month, day);
    }

    /** Weekday of an old-style date. */
    public static DayOfWeek weekday(LocalDate oldStyle) {
        return civil(oldStyle).getDayOfWeek();
    }

    /** The last Sunday strictly before an old-style date. */
    public static LocalDate sundayBefore(LocalDate oldStyle) {
        return oldStyle.minusDays(weekday(oldStyle).getValue() % 7 == 0 ? 7 : weekday(oldStyle).getValue());
    }

    /** The first Sunday strictly after an old-style date. */
    public static LocalDate sundayAfter(LocalDate oldStyle) {
        return oldStyle.plusDays(7 - weekday(oldStyle).getValue() % 7);
    }

    /** Civil date of an old-style date: only for the second date column of the calendar. */
    public static LocalDate civil(LocalDate oldStyle) {
        return oldStyle.plusDays(CIVIL_OFFSET_DAYS);
    }
}
