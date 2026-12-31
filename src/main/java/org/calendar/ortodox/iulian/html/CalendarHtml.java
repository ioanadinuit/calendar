package org.calendar.ortodox.iulian.html;

import org.calendar.ortodox.iulian.model.Luna;
import org.calendar.ortodox.iulian.model.Post;
import org.calendar.ortodox.iulian.model.ZiCalendar;
import org.calendar.ortodox.iulian.model.ZiSaptamana;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.List;

import static java.time.DayOfWeek.SATURDAY;
import static java.time.DayOfWeek.SUNDAY;
import static java.time.DayOfWeek.THURSDAY;
import static java.time.DayOfWeek.TUESDAY;

public class CalendarHtml {
    private static final String HTML_HEADER = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"><title>Calendar 2025</title></head><body>\n";
    private static final String HTML_FOOTER = "</body></html>";
    private static final String MONTH = "<h3 style=\"color:red;margin-left: 10px;page-break-before: always;\">%s</h3>\n";
    private static final String TABLE = "<table style=\"border-collapse: collapse; \" cellpadding=\"8\"><tbody>\n";
    private static final String TABLE_CLOSE = "</tbody></table>\n";
    private static final String ROW = "<tr style=\"color:%s;border-bottom:1pt solid black;\"><td> %s</td><td> %d</td><td>  %d</td><td>%s</td><td>%s</td><td>%s</td></tr>\n";

    private FileWriter fileWriter;
    private Luna luna;

    public CalendarHtml(String fileName) {
        luna = new Luna();
        try {
            URL resource = getClass().getClassLoader().getResource(fileName);

            if (resource != null) {
                // If file exists in resources, use it
                fileWriter = new FileWriter(resource.getPath());
            } else {
                // If file doesn't exist in resources, create it in the current directory
                // or you can specify a different directory
                File file = new File(fileName);

                // Create parent directories if they don't exist
                File parentDir = file.getParentFile();
                if (parentDir != null && !parentDir.exists()) {
                    parentDir.mkdirs();
                }

                // Create the file if it doesn't exist
                if (!file.exists()) {
                    file.createNewFile();
                }

                fileWriter = new FileWriter(file);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void writeToHtml(List<ZiCalendar> ziCalendarList) {
        try {
            fileWriter.write(HTML_HEADER);
            int monthInt = ziCalendarList.get(0).getVeche().getMonth().getValue();
            fileWriter.write(String.format(MONTH, luna.getByKey(monthInt)));
            fileWriter.write(TABLE);
            for (ZiCalendar zi : ziCalendarList) {
                if (monthInt + 1 == zi.getVeche().getMonth().getValue()) {
                    monthInt++;
                    fileWriter.write(TABLE_CLOSE);
                    fileWriter.write(String.format(MONTH, luna.getByKey(monthInt)));
                    fileWriter.write(TABLE);
                }
                String row = "";
                String numeSarbatoare = zi.getNume().toUpperCase();
                switch (zi.getSarbatoare()) {
                    case NONE:
                    case MONAHICEASCA:
                        row = formatRow(zi, "black");
                        break;
                    case SFINTI:
                        if (!numeSarbatoare.contains("Sfinţii 40 de Mucenici")
                                && (zi.getZiSaptamana().equals(ZiSaptamana.MONDAY.getValue())
                                || zi.getZiSaptamana().equals(ZiSaptamana.WEDNESDAY.getValue())
                                || zi.getZiSaptamana().equals(ZiSaptamana.FRIDAY.getValue()))) {
                            zi.setPost(Post.ULEI_VIN);
                        }
                        if ((numeSarbatoare.contains("TĂIEREA CAPULUI SFÂNTULUI IOAN BOTEZĂTORUL")
                                || zi.getNume().contains("ÎNĂLŢAREA SFINTEI CRUCI")
                                || zi.getNume().contains("AJUNUL NAŞTERII DOMNULUI")
                                || zi.getNume().toUpperCase().contains("AJUNUL BOTEZULUI DOMNULUI"))) {
                            zi.setPost(Post.POST);
                        }

                        if (List.of("L", "M", "V").contains(zi.getZiSaptamana())
                                && (zi.getNume().toUpperCase().equals("SOBORUL SFÂNTULUI IOAN BOTEZĂTORUL")
                                || zi.getNume().toUpperCase().equals("NAŞTEREA SFÂNTULUI IOAN BOTEZĂTORUL")
                                || zi.getNume().toUpperCase().equals("SFINŢII, SLĂVIŢII ŞI ÎNTRU TOT LĂUDAŢII APOSTOLI PETRU ŞI PAVEL"))) {
                            zi.setPost(Post.PESTE);
                        }

                        if (List.of("L", "M", "V").contains(zi.getZiSaptamana())
                                && zi.getNume().toUpperCase().equals("SOBORUL SFINŢILOR 12 APOSTOLI")) {
                            zi.setPost(Post.ULEI_VIN);
                        }

                        row = formatRow(zi, "red");
                        break;
                    case IMPARATEASCA:
                    case DUBLA:
                        if (numeSarbatoare.contains("BOTEZUL DOMNULUI")
                                || zi.getNume().toUpperCase().contains("NAŞTEREA DOMNULUI")
                                || zi.getNume().toUpperCase().contains("SFINTELE PASTI")
                                || zi.getNume().toUpperCase().contains("SFANTA TREIME")) {
                            if (List.of(TUESDAY, THURSDAY, SATURDAY, SUNDAY).contains(zi.getNoua().getDayOfWeek())) {
                                zi.setPost(null);
                            } else {
                                zi.setPost(Post.HARTI);
                            }
                        } else {
                            if (List.of(TUESDAY, THURSDAY, SATURDAY, SUNDAY).contains(zi.getNoua().getDayOfWeek())) {
                                zi.setPost(null);
                            } else {
                                zi.setPost(Post.PESTE);
                            }
                            if (zi.getNume().toUpperCase().contains("SCHIMBAREA LA FAŢĂ A DOMNULUI")
                                || zi.getNume().toUpperCase().equals("INTRAREA MAICII DOMNULUI ÎN BISERICĂ")) {
                                zi.setPost(Post.PESTE);
                            }
                            if (zi.getNume().toUpperCase().contains("INTRAREA DOMNULUI IISUS HRISTOS IN IERUSALIM")) {
                                zi.setPost(Post.ULEI_VIN);
                            }
                            if (zi.getNume().toUpperCase().contains("ÎNĂLŢAREA SFINTEI CRUCI")) {
                                zi.setPost(Post.POST);
                            }
                        }
                        row = formatRow(zi, "red");
                        break;
                }
                if (zi.isDuminica()) {
                    row = row.replace("black", "red");
                }
                fileWriter.write(row);
            }
            fileWriter.write(TABLE_CLOSE);
            fileWriter.write(HTML_FOOTER);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String formatRow(ZiCalendar zi, String culoare) {
        return String.format(ROW,
                culoare,
                zi.getZiSaptamana(),
                zi.getVeche().getDayOfMonth(),
                zi.getNoua().getDayOfMonth(),
                zi.getSarbatoare().getValue().equals("0.0") ? "" : zi.getSarbatoare().getValue(),
                zi.getNume().replace("|", "<br/>"),
                zi.getPost() != null ? zi.getPost().getValue() : "");
    }

    public void closeHtml() {
        try {
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
