package org.calendar.ortodox.iulian;

import java.time.LocalDate;

/**
 * Julian (old style) paschalion. Every date handed out is a civil (Gregorian) date;
 * the 13-day difference holds for 1901-2099.
 */
public final class Paschalion {

    private static final int STYLE_OFFSET_DAYS = 13;

    private Paschalion() {
    }

    /** Civil date of Pascha in the given year. */
    public static LocalDate pascha(int year) {
        int a = year % 4;
        int b = year % 7;
        int c = year % 19;
        int d = (19 * c + 15) % 30;
        int e = (2 * a + 4 * b - d + 34) % 7;
        int month = (d + e + 114) / 31;
        int day = (d + e + 114) % 31 + 1;
        return fromJulian(year, month, day);
    }

    /** Civil date of an old-style date. */
    public static LocalDate fromJulian(int year, int month, int day) {
        return LocalDate.of(year, month, day).plusDays(STYLE_OFFSET_DAYS);
    }

    /** Old-style date of a civil date. */
    public static LocalDate toJulian(LocalDate civil) {
        return civil.minusDays(STYLE_OFFSET_DAYS);
    }
}
