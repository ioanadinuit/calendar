package org.calendar.ortodox.iulian;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

/**
 * Writes the year as a printable HTML page: a cover with the fasts and the legend, then the
 * old-style months, one row per day. The layout sets the type size: one A4 page per month, or
 * large type on two pages per month (the month heading repeats).
 */
public final class CalendarHtml {

    private static final String[] MONTHS = {"Ianuarie", "Februarie", "Martie", "Aprilie", "Mai", "Iunie",
        "Iulie", "August", "Septembrie", "Octombrie", "Noiembrie", "Decembrie"};
    private static final String[] WEEKDAYS = {"L", "Ma", "Mi", "J", "V", "S", "D"};

    private static final String STYLE = """
            @page{size:A4;margin:8mm 9mm 8mm}
            *{box-sizing:border-box}
            body{font-family:Georgia,'Times New Roman','Liberation Serif',serif;color:#1c1c1c;margin:0;
              font-size:%spt;line-height:1.15;-webkit-print-color-adjust:exact;print-color-adjust:exact}
            .page{page-break-after:always;max-width:192mm;margin:0 auto}
            .page:last-child{page-break-after:auto}
            .red,.red td{color:#a3122a}
            h2{font-size:1.7em;font-weight:normal;letter-spacing:.28em;text-transform:uppercase;color:#a3122a;
              text-align:center;margin:0}
            .sub{text-align:center;font-style:italic;color:#555;margin:.2em 0 .4em;font-size:.78em;font-weight:normal}
            .rule{border:0;border-top:1.2pt solid #a3122a;border-bottom:.4pt solid #a3122a;height:2.2pt;margin:0 0 1mm}
            table{border-collapse:collapse;width:100%%}
            th{font-weight:normal;font-style:italic;color:#555;font-size:.7em;text-align:left;padding:0 1.5mm .1em}
            th.month{padding:0;font-style:normal;font-size:1em}
            tr.day{border-bottom:.3pt solid #c9c2b8;page-break-inside:avoid}
            tr.day td{padding:.11em 1.5mm;vertical-align:top}
            tr.sunday{background:#faf1ee;border-top:.6pt solid #a3122a}
            td.sv{font-weight:bold;font-size:1.18em;text-align:right;width:2em;line-height:1.05}
            td.sn{color:#555;font-size:.82em;white-space:nowrap;width:4.6em;padding-top:.5em}
            tr.red td.sn{color:#a3122a}
            td.wd{width:2.1em}
            td.mark{width:2.1em;white-space:nowrap;font-weight:bold}
            td.fast{white-space:nowrap;text-align:right;font-style:italic}
            .sunday-name{font-weight:bold}
            .readings{font-style:italic}
            .note{color:#1f3f8f;font-style:italic;font-weight:bold}
            .foot{text-align:center;color:#666;font-size:.67em;margin-top:.3em}
            .cover{text-align:center;padding-top:38mm}
            .cover .cross svg{width:22mm;height:30mm;fill:#a3122a}
            .cover h1{font-size:30pt;font-weight:normal;letter-spacing:.16em;text-transform:uppercase;
              color:#a3122a;margin:8mm 0 2mm}
            .cover .year{font-size:64pt;color:#a3122a;letter-spacing:.08em;margin:4mm 0 6mm}
            .cover .style{font-size:13pt;font-style:italic}
            .cover table{width:auto;margin:10mm auto 0;font-size:13pt}
            .cover td{padding:1.2mm 4mm;text-align:left}
            .cover td.what{font-weight:bold}
            .cover .legend{margin:12mm auto 0;font-size:12pt;line-height:1.7;max-width:175mm}
            @media screen{body{background:#eee}.page{background:#fff;margin:6mm auto;padding:8mm 9mm;
              box-shadow:0 0 4px #999}}
            """;

    /** A plain cross with all four arms whole, drawn so it prints the same on any computer. */
    private static final String CROSS = "<svg viewBox=\"0 0 22 30\"><rect x=\"9.5\" y=\"0\" width=\"3\" height=\"30\"/>"
            + "<rect x=\"2\" y=\"8\" width=\"18\" height=\"3\"/></svg>";

    /** Type size of the month pages. */
    public enum Layout {
        /** One A4 page per month. */
        COMPACT("10.0"),
        /** Large type, two A4 pages per month. */
        LARGE("13.5");

        private final String bodyPoints;

        Layout(String bodyPoints) {
            this.bodyPoints = bodyPoints;
        }
    }

    private final Layout layout;

    public CalendarHtml(Layout layout) {
        this.layout = layout;
    }

    public String render(int julianYear, List<CalendarDay> days) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html lang=\"ro\"><head><meta charset=\"UTF-8\"><title>Calendar creștin ortodox ")
                .append(julianYear).append("</title><style>").append(STYLE.formatted(layout.bodyPoints)).append("</style></head><body>\n");
        appendCover(html, julianYear);
        for (int month = 1; month <= 12; month++) {
            int current = month;
            appendMonth(html, julianYear, month,
                    days.stream().filter(d -> d.julianDate().getMonthValue() == current).toList());
        }
        return html.append("</body></html>").toString();
    }

    private void appendCover(StringBuilder html, int year) {
        LocalDate pascha = Paschalion.pascha(year);
        html.append("<div class=\"page cover\"><div class=\"cross\">" + CROSS + "</div>")
                .append("<h1>Calendar creștin ortodox</h1><div class=\"style\">pe stil vechi</div>")
                .append("<div class=\"year\">").append(year).append("</div><hr class=\"rule\"/><table>");
        appendCoverRow(html, "Sfintele Paști", pascha, null);
        appendCoverRow(html, "Postul Sfintelor Paști", pascha.minusDays(48), pascha.minusDays(1));
        appendCoverRow(html, "Postul Sfinților Apostoli", pascha.plusDays(57), LocalDate.of(year, 6, 28));
        appendCoverRow(html, "Postul Adormirii Maicii Domnului", LocalDate.of(year, 8, 1), LocalDate.of(year, 8, 14));
        appendCoverRow(html, "Postul Nașterii Domnului", LocalDate.of(year, 11, 15), LocalDate.of(year, 12, 24));
        html.append("</table><div class=\"legend\">")
                .append("<span class=\"red\"><b>(†)</b></span> sărbători mari &nbsp;·&nbsp; ")
                .append("<span class=\"red\"><b>†)</b></span> sărbători mijlocii &nbsp;·&nbsp; <b>†</b> sărbători mici<br/>")
                .append("<i>(ulei și vin)</i> dezlegare la ulei și vin &nbsp;·&nbsp; <i>(pește)</i> dezlegare la pește<br/>")
                .append("<i>(harți)</i> zi fără post &nbsp;·&nbsp; <i>(brânză, ouă, pește)</i> în săptămâna albă<br/>")
                .append("<i>(post)</i>, <i>(post negru)</i> zile de post rânduite la dată<br/>")
                .append("În fiecare lună: SV — data pe stil vechi, SN — data pe stil nou.</div></div>\n");
    }

    private void appendCoverRow(StringBuilder html, String what, LocalDate from, LocalDate to) {
        html.append("<tr><td class=\"what\">").append(what).append("</td><td>").append(longDate(from));
        if (to != null) {
            html.append(" – ").append(longDate(to));
        }
        html.append("</td></tr>");
    }

    /** Old-style date in words, with the civil date in brackets. */
    private String longDate(LocalDate oldStyle) {
        LocalDate civil = Paschalion.civil(oldStyle);
        return oldStyle.getDayOfMonth() + " " + MONTHS[oldStyle.getMonthValue() - 1].toLowerCase()
                + " (" + civil.getDayOfMonth() + " " + MONTHS[civil.getMonthValue() - 1].toLowerCase() + ")";
    }

    private void appendMonth(StringBuilder html, int year, int month, List<CalendarDay> days) {
        html.append("<div class=\"page\"><table><thead><tr><th colspan=\"6\" class=\"month\"><h2>")
                .append(MONTHS[month - 1]).append("</h2><div class=\"sub\">").append(year).append(" · ")
                .append(days.size()).append(" zile · stil vechi</div><hr class=\"rule\"/></th></tr>\n<tr>")
                .append("<th>SV</th><th>SN</th><th></th><th></th><th></th><th></th></tr></thead><tbody>\n");
        days.forEach(day -> appendRow(html, day));
        html.append("</tbody></table><div class=\"foot\">Calendar creștin ortodox pe stil vechi ")
                .append(year).append("</div></div>\n");
    }

    /** Columns: old-style day, civil day and month, weekday, mark, names, fast. */
    private void appendRow(StringBuilder html, CalendarDay day) {
        boolean sunday = day.weekday() == DayOfWeek.SUNDAY;
        boolean red = sunday || day.rank() == Rank.GREAT || day.rank() == Rank.RED;
        html.append("<tr class=\"day").append(sunday ? " sunday" : "").append(red ? " red" : "")
                .append("\"><td class=\"sv\">").append(day.julianDate().getDayOfMonth())
                .append("</td><td class=\"sn\">").append(day.civilDate().getDayOfMonth()).append(' ')
                .append(MONTHS[day.civilDate().getMonthValue() - 1].substring(0, 3).toLowerCase())
                .append("</td><td class=\"wd\">").append(WEEKDAYS[day.weekday().getValue() - 1])
                .append("</td><td class=\"mark\">").append(day.rank().mark()).append("</td><td>");
        appendNames(html, day);
        html.append("</td><td class=\"fast\">").append(day.fast().label()).append("</td></tr>\n");
    }

    private void appendNames(StringBuilder html, CalendarDay day) {
        if (day.sunday() != null) {
            String tone = SundayNamer.toneOf(day.julianDate());
            html.append("<span class=\"sunday-name\">").append(day.sunday().name()).append("</span><br/>")
                    .append("<span class=\"readings\">").append(day.sunday().readings())
                    .append(tone.isEmpty() ? "" : "; " + tone).append("</span><br/>");
        }
        for (String note : day.notes()) {
            html.append("<span class=\"note\">").append(note).append("</span><br/>");
        }
        html.append(String.join("; ", day.saints()));
    }
}
