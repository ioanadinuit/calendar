package org.calendar.ortodox.iulian;

import org.calendar.ortodox.iulian.dates.GenerateDates;
import org.calendar.ortodox.iulian.dates.SfintelePasti;
import org.calendar.ortodox.iulian.html.CalendarHtml;
import org.calendar.ortodox.iulian.model.ZiCalendar;
import org.calendar.ortodox.iulian.pasers.CalendarReader;

import java.time.LocalDate;
import java.util.List;

public class AppStart {
    private static final String FILE = "calendar.xlsx";

    public static void main(String[] args) {

        CalendarReader calendarReader = new CalendarReader();
        calendarReader.openWorkbook(FILE);
        List<ZiCalendar> ziList = calendarReader.getSheet();
        calendarReader.closeWorkBook();
        GenerateDates generateDates = new GenerateDates();
        generateDates.genereazaData(ziList);
        ziList.forEach(
            ziCalendar -> System.out.println(ziCalendar)
        );
        LocalDate sfPasti = LocalDate.of(2026, 04, 12);
        SfintelePasti sfintelePasti = new SfintelePasti(sfPasti);
        ziList = sfintelePasti.genereazaSarbatoriSfPasti(ziList);
        CalendarHtml calendarHtml = new CalendarHtml("calendar-2026.html");
        calendarHtml.writeToHtml(ziList);
        calendarHtml.closeHtml();
    }
}
