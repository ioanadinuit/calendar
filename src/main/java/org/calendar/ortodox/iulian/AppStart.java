package org.calendar.ortodox.iulian;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Usage: AppStart [old-style year] [output folder]. Writes calendar-YEAR.html (one page per month)
 * and calendar-YEAR-mare.html (large type); also prints one line per day, for checking.
 */
public final class AppStart {

    public static void main(String[] args) throws IOException {
        int year = args.length > 0 ? Integer.parseInt(args[0]) : 2027;
        Path folder = Path.of(args.length > 1 ? args[1] : ".");
        List<CalendarDay> days = new CalendarBuilder().build(year);
        write(folder.resolve("calendar-" + year + ".html"), CalendarHtml.Layout.COMPACT, year, days);
        write(folder.resolve("calendar-" + year + "-mare.html"), CalendarHtml.Layout.LARGE, year, days);
        days.forEach(AppStart::printDay);
    }

    private static void write(Path output, CalendarHtml.Layout layout, int year, List<CalendarDay> days)
            throws IOException {
        Files.writeString(output, new CalendarHtml(layout).render(year, days), StandardCharsets.UTF_8);
        System.out.println("Scris: " + output.toAbsolutePath());
    }

    private static void printDay(CalendarDay day) {
        String names = String.join(" | ", day.notes()) + " " + String.join(" | ", day.saints());
        System.out.printf("%s (civil %s) %-3s %-4s %-22s %s%s%n", day.julianDate(), day.civilDate(),
                day.weekday().toString().substring(0, 3), day.rank().mark(),
                day.fast(), day.sunday() != null ? "[" + day.sunday().name() + "] " : "", names.trim());
    }
}
