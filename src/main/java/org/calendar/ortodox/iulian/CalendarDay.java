package org.calendar.ortodox.iulian;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

/**
 * One day of the calendar, by its old-style date; civilDate is only the second date column. sunday is null on days that are not named Sundays;
 * notes are the Pascha-tied feasts and fast openings, saints the names from the sheet.
 */
public record CalendarDay(LocalDate julianDate, DayOfWeek weekday, LocalDate civilDate, Rank rank, Sunday sunday,
                          List<String> notes, List<String> saints, FastLevel fast) {
}
