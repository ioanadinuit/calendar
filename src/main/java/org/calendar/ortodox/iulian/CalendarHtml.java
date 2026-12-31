package org.calendar.ortodox.iulian;

import java.time.DayOfWeek;
import java.util.List;

/** Writes the year as HTML: one table per old-style month, one row per day. */
public final class CalendarHtml {

    private static final String[] MONTHS = {"Ianuarie", "Februarie", "Martie", "Aprilie", "Mai", "Iunie",
        "Iulie", "August", "Septembrie", "Octombrie", "Noiembrie", "Decembrie"};
    private static final String[] WEEKDAYS = {"L", "Ma", "Mi", "J", "V", "S", "D"};

    private static final String STYLE = """
            body{font-family:Georgia,serif}
            h3{color:red;margin-left:10px;page-break-before:always}
            h3.first{page-break-before:avoid}
            table{border-collapse:collapse;width:100%}
            tr{border-bottom:1pt solid black}
            td{padding:8px;vertical-align:top}
            td.num{white-space:nowrap;text-align:right}
            tr.red{color:red}
            .sunday{font-weight:bold}
            .readings{font-style:italic}
            .note{color:blue;font-style:italic;font-weight:bolder}
            td.fast{white-space:nowrap}
            """;

    public String render(int julianYear, List<CalendarDay> days) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html lang=\"ro\"><head><meta charset=\"UTF-8\"><title>Calendar ")
                .append(julianYear).append("</title><style>").append(STYLE).append("</style></head><body>\n");
        int month = 0;
        for (CalendarDay day : days) {
            if (day.julianDate().getMonthValue() != month) {
                month = day.julianDate().getMonthValue();
                appendMonthHeader(html, month, julianYear);
            }
            appendRow(html, day);
        }
        return html.append("</tbody></table>\n</body></html>").toString();
    }

    private void appendMonthHeader(StringBuilder html, int month, int julianYear) {
        if (month > 1) {
            html.append("</tbody></table>\n");
        }
        html.append("<h3").append(month == 1 ? " class=\"first\"" : "").append(">")
                .append(MONTHS[month - 1]).append(' ').append(julianYear).append("</h3>\n")
                .append("<table><tbody>\n");
    }

    /** Columns: weekday, old-style day, civil day and month, mark, names, fast. */
    private void appendRow(StringBuilder html, CalendarDay day) {
        boolean red = day.civilDate().getDayOfWeek() == DayOfWeek.SUNDAY
                || day.rank() == Rank.GREAT || day.rank() == Rank.RED;
        html.append("<tr").append(red ? " class=\"red\"" : "").append("><td>")
                .append(WEEKDAYS[day.civilDate().getDayOfWeek().getValue() - 1])
                .append("</td><td class=\"num\">").append(day.julianDate().getDayOfMonth())
                .append("</td><td class=\"num\">").append(day.civilDate().getDayOfMonth()).append(' ')
                .append(MONTHS[day.civilDate().getMonthValue() - 1].substring(0, 3).toLowerCase())
                .append("</td><td>").append(day.rank().mark()).append("</td><td>");
        appendNames(html, day);
        html.append("</td><td class=\"fast\">").append(day.fast().label()).append("</td></tr>\n");
    }

    private void appendNames(StringBuilder html, CalendarDay day) {
        if (day.sunday() != null) {
            String tone = SundayNamer.toneOf(day.civilDate());
            html.append("<span class=\"sunday\">").append(day.sunday().name()).append("</span><br/>")
                    .append("<span class=\"readings\">").append(day.sunday().readings())
                    .append(tone.isEmpty() ? "" : "; " + tone).append("</span><br/>");
        }
        for (String note : day.notes()) {
            html.append("<span class=\"note\">").append(note).append("</span><br/>");
        }
        html.append(String.join("<br/>", day.saints()));
    }
}
