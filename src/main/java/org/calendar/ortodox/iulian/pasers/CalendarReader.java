package org.calendar.ortodox.iulian.pasers;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.calendar.ortodox.iulian.model.Sarbatoare;
import org.calendar.ortodox.iulian.model.ZiCalendar;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Slf4j
public class CalendarReader {
    private Workbook workbook;

    public void openWorkbook(String fileName) {
        URL resource = getClass().getClassLoader().getResource(fileName);
        log.info("File path:" + resource.getPath());
        try {
            FileInputStream file = new FileInputStream(resource.getPath());
            workbook = new XSSFWorkbook(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<ZiCalendar> getSheet() {
        List<ZiCalendar> zileleCalendarului = new ArrayList<>();
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            ZiCalendar zi = new ZiCalendar();
            if (row.getPhysicalNumberOfCells() < 2) {
                break;
            }
            Cell cell1 = row.getCell(0);
            if (cell1.getCellType().equals(CellType.NUMERIC)) {
                zi.setSarbatoare(Sarbatoare.fromValue(String.valueOf(row.getCell(0).getNumericCellValue())));
            } else {
                String value = row.getCell(0).getStringCellValue();
                if (Objects.isNull(value) || value.isBlank()) {
                    break;
                }
                zi.setSarbatoare(Sarbatoare.fromValue(row.getCell(0).getStringCellValue()));
            }
            zi.setNume(row.getCell(1).getStringCellValue());
            zileleCalendarului.add(zi);
        }
        return zileleCalendarului;
    }

    public void closeWorkBook() {
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
