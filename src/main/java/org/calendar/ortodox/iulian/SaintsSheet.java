package org.calendar.ortodox.iulian;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * The saints of every old-style day, one sheet row per day starting with 1 January:
 * column A the mark, column B the names separated by "|".
 * calendar.xlsx has 365 rows, calendarBisect.xlsx 366.
 */
public final class SaintsSheet {

    public record Entry(Rank rank, List<String> names) {
    }

    private final List<Entry> entries = new ArrayList<>();

    public SaintsSheet(int julianYear) {
        String file = julianYear % 4 == 0 ? "/calendarBisect.xlsx" : "/calendar.xlsx";
        try (InputStream in = SaintsSheet.class.getResourceAsStream(file);
             Workbook workbook = new XSSFWorkbook(in)) {
            DataFormatter formatter = new DataFormatter();
            for (Row row : workbook.getSheetAt(0)) {
                String names = formatter.formatCellValue(row.getCell(1));
                if (names.isBlank()) {
                    break;
                }
                entries.add(new Entry(Rank.fromSheet(formatter.formatCellValue(row.getCell(0))), split(names)));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private List<String> split(String names) {
        return Arrays.stream(names.split("\\|")).map(String::trim).filter(n -> !n.isEmpty()).toList();
    }

    public Entry on(LocalDate julianDate) {
        return entries.get(julianDate.getDayOfYear() - 1);
    }
}
