package org.calendar.ortodox.iulian.dates;

import org.calendar.ortodox.iulian.model.ZiCalendar;
import org.calendar.ortodox.iulian.model.ZiSaptamana;

import java.time.LocalDate;
import java.util.List;

public class GenerateDates {

    public void genereazaData(List<ZiCalendar> zileleAnului) {
        int year = LocalDate.now().getYear();
        if (LocalDate.now().getMonth().getValue() > 2) {
            year++;
        }
        LocalDate anNou = LocalDate.of(year, 1, 14);
        for (ZiCalendar zi : zileleAnului) {
            zi.setZiSaptamana(ziSaptamana(anNou.getDayOfWeek().name()));
            zi.setNoua(anNou);
            zi.setVeche(anNou.minusDays(13));
            zi.setDuminica(zi.getZiSaptamana().equals("D") ? true : false);
            anNou = anNou.plusDays(1);
        }
    }

    public String ziSaptamana(String dayOfWeekName) {
        ZiSaptamana ziSaptamana = ZiSaptamana.valueOf(dayOfWeekName);
        switch (ziSaptamana) {
            case MONDAY:
                return ZiSaptamana.MONDAY.getValue();
            case TUESDAY:
                return ZiSaptamana.TUESDAY.getValue();
            case WEDNESDAY:
                return ZiSaptamana.WEDNESDAY.getValue();
            case THURSDAY:
                return ZiSaptamana.THURSDAY.getValue();
            case FRIDAY:
                return ZiSaptamana.FRIDAY.getValue();
            case SATURDAY:
                return ZiSaptamana.SATURDAY.getValue();
            case SUNDAY:
                return ZiSaptamana.SUNDAY.getValue();
            default:
                throw new IllegalArgumentException("Could not generate day of week");
        }
    }
}
