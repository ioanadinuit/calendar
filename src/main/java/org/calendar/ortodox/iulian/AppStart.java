package org.calendar.ortodox.iulian;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Usage: AppStart [old-style year] [output.html]. Also prints one line per day, for checking. */
public final class AppStart {

    public static void main(String[] args) throws IOException {
        int year = args.length > 0 ? Integer.parseInt(args[0]) : 2027;
        Path output = Path.of(args.length > 1 ? args[1] : "calendar-" + year + ".html");
        List<CalendarDay> days = new CalendarBuilder().build(year);
        Files.writeString(output, new CalendarHtml().render(year, days), StandardCharsets.UTF_8);
        days.forEach(AppStart::printDay);
        System.out.println("Scris: " + output.toAbsolutePath());
    }

    private static void printDay(CalendarDay day) {
        String names = String.join(" | ", day.notes()) + " " + String.join(" | ", day.saints());
        System.out.printf("%s (v. %s) %-3s %-4s %-22s %s%s%n", day.civilDate(), day.julianDate(),
                day.civilDate().getDayOfWeek().toString().substring(0, 3), day.rank().mark(),
                day.fast(), day.sunday() != null ? "[" + day.sunday().name() + "] " : "", names.trim());
    }
}
