package org.calendar.ortodox.iulian;

import static org.calendar.ortodox.iulian.Paschalion.pascha;
import static org.calendar.ortodox.iulian.Paschalion.sundayAfter;
import static org.calendar.ortodox.iulian.Paschalion.sundayBefore;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Places the Sundays of an old-style year, on old-style dates: Triodion and Pentecostarion by Pascha, the Sundays
 * after Pentecost in a row up to the Exaltation of the Cross, the Luke Sundays by their
 * old-style dates, and the left-over Sundays before the next Triodion.
 */
public final class SundayNamer {

    /** Luke Sundays read in a row on the Sundays no dated Sunday claims. */
    private static final List<Integer> FLOATING_LUKE = List.of(18, 19, 20, 23, 24, 25, 26);
    private static final int EXTRA_LUKE = 31;

    /** Index = how many Sundays fit between the Sunday after Theophany and the Triodion. */
    private static final int[][] BEFORE_TRIODION = {
        {}, {32}, {29, 32}, {29, 32, 17}, {29, 31, 32, 17},
        {29, 31, 32, 16, 17}, {29, 31, 32, 15, 16, 17}
    };

    /** Index = weeks after Pascha. */
    private static final int[] PENTECOSTARION_MATINS = {0, 1, 4, 5, 7, 8, 10};

    private final Map<LocalDate, Sunday> names = new HashMap<>();

    public SundayNamer(int year) {
        addCycle(year - 1);
        addCycle(year);
    }

    /** That Sunday, or null when the day is not a named Sunday. */
    public Sunday sundayOn(LocalDate oldStyleDate) {
        return names.get(oldStyleDate);
    }

    /**
     * Tone and Matins Gospel of a Sunday, counted from the last Pascha: tone 1 on Thomas Sunday,
     * Matins Gospel 1 on All Saints. Empty on Palm Sunday, Pascha and Pentecost.
     */
    public static String toneOf(LocalDate sunday) {
        LocalDate thisYear = pascha(sunday.getYear());
        LocalDate last = sunday.isBefore(thisYear) ? pascha(sunday.getYear() - 1) : thisYear;
        int weeks = (int) (java.time.temporal.ChronoUnit.DAYS.between(last, sunday) / 7);
        boolean palmSunday = sunday.equals(thisYear.minusWeeks(1));
        if (palmSunday || weeks == 0 || weeks == 7) {
            return "";
        }
        int tone = (weeks - 1) % 8 + 1;
        int matinsGospel = weeks < 7 ? PENTECOSTARION_MATINS[weeks] : (weeks - 8) % 11 + 1;
        return "glas " + tone + ", voscri. " + matinsGospel;
    }

    /** One cycle: from the Triodion of that year to the eve of the next Triodion. */
    private void addCycle(int year) {
        LocalDate pascha = pascha(year);
        addPaschalSundays(pascha);
        LocalDate afterCross = addSundaysUpToTheCross(pascha, year);
        addFathersOfSixCouncils(year);
        addLukeSundays(afterCross, year);
        LocalDate afterTheophany = addNativitySundays(year);
        addSundaysBeforeTriodion(afterTheophany, pascha(year + 1).minusWeeks(10));
        addFeastSundays(year);
    }

    /** The Cross, Nativity or Theophany on a Sunday: the day is still written as a Sunday. */
    private void addFeastSundays(int year) {
        addIfSunday(LocalDate.of(year, 9, 14), SundayNames.ON_CROSS);
        addIfSunday(LocalDate.of(year, 12, 25), SundayNames.ON_NATIVITY);
        addIfSunday(LocalDate.of(year + 1, 1, 6), SundayNames.ON_THEOPHANY);
    }

    private void addIfSunday(LocalDate feast, Sunday sunday) {
        if (Paschalion.weekday(feast) == java.time.DayOfWeek.SUNDAY) {
            names.put(feast, sunday);
        }
    }

    private void addPaschalSundays(LocalDate pascha) {
        for (int week = -10; week <= 7; week++) {
            names.put(pascha.plusWeeks(week), SundayNames.paschal(week));
        }
    }

    private LocalDate addSundaysUpToTheCross(LocalDate pascha, int year) {
        LocalDate cross = LocalDate.of(year, 9, 14);
        LocalDate beforeCross = sundayBefore(cross);
        LocalDate afterCross = sundayAfter(cross);
        LocalDate sunday = pascha.plusWeeks(8);
        for (int number = 1; sunday.isBefore(beforeCross); number++) {
            names.put(sunday, SundayNames.afterPentecost(number));
            sunday = sunday.plusWeeks(1);
        }
        names.put(beforeCross, SundayNames.BEFORE_CROSS);
        names.put(afterCross, SundayNames.AFTER_CROSS);
        return afterCross;
    }

    /** The Sunday of 13-19 July (old style) also keeps the Fathers of the first six Councils. */
    private void addFathersOfSixCouncils(int year) {
        LocalDate sunday = sundayAfter(LocalDate.of(year, 7, 12));
        Sunday named = names.get(sunday);
        names.put(sunday, new Sunday(named.name() + SundayNames.SIX_COUNCILS, named.readings()));
    }

    private void addLukeSundays(LocalDate afterCross, int year) {
        Deque<Integer> floating = new ArrayDeque<>(FLOATING_LUKE);
        LocalDate beforeNativity = sundayBefore(LocalDate.of(year, 12, 25));
        LocalDate sunday = afterCross.plusWeeks(1);
        while (sunday.isBefore(beforeNativity)) {
            int dated = datedLukeSunday(MonthDay.from(sunday));
            int number = dated > 0 ? dated : floating.isEmpty() ? EXTRA_LUKE : floating.poll();
            names.put(sunday, SundayNames.afterPentecost(number));
            sunday = sunday.plusWeeks(1);
        }
        names.put(beforeNativity, SundayNames.BEFORE_NATIVITY);
    }

    /** The Luke Sunday tied to that old-style date, 0 when none is. */
    private int datedLukeSunday(MonthDay julian) {
        if (within(julian, 10, 11, 10, 17)) return 21;
        if (within(julian, 10, 30, 11, 5)) return 22;
        if (within(julian, 11, 24, 11, 30)) return 30;
        if (within(julian, 12, 4, 12, 10)) return 27;
        if (within(julian, 12, 11, 12, 17)) return 28;
        return 0;
    }

    private LocalDate addNativitySundays(int year) {
        LocalDate theophany = LocalDate.of(year + 1, 1, 6);
        LocalDate first = sundayAfter(LocalDate.of(year, 12, 25));
        LocalDate second = first.plusWeeks(1);
        if (second.isBefore(theophany)) {
            names.put(first, SundayNames.AFTER_NATIVITY);
            names.put(second, SundayNames.BEFORE_THEOPHANY);
        } else {
            names.put(first, SundayNames.AFTER_NATIVITY_BEFORE_THEOPHANY);
        }
        LocalDate afterTheophany = sundayAfter(theophany);
        names.put(afterTheophany, SundayNames.AFTER_THEOPHANY);
        return afterTheophany;
    }

    private void addSundaysBeforeTriodion(LocalDate afterTheophany, LocalDate triodion) {
        LocalDate first = afterTheophany.plusWeeks(1);
        int count = 0;
        for (LocalDate s = first; s.isBefore(triodion); s = s.plusWeeks(1)) {
            count++;
        }
        int[] numbers = BEFORE_TRIODION[Math.min(count, BEFORE_TRIODION.length - 1)];
        for (int i = 0; i < numbers.length; i++) {
            names.put(first.plusWeeks(i), SundayNames.afterPentecost(numbers[i]));
        }
    }

    static boolean within(MonthDay day, int fromMonth, int fromDay, int toMonth, int toDay) {
        return !day.isBefore(MonthDay.of(fromMonth, fromDay))
                && !day.isAfter(MonthDay.of(toMonth, toDay));
    }
}
