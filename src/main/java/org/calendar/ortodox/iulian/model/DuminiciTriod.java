package org.calendar.ortodox.iulian.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.calendar.ortodox.iulian.model.Post.CANONUL;
import static org.calendar.ortodox.iulian.model.Post.EVANGHELII;
import static org.calendar.ortodox.iulian.model.Post.PESTE;
import static org.calendar.ortodox.iulian.model.Post.PROHODUL;
import static org.calendar.ortodox.iulian.model.Post.SAMBATA_MARE;
import static org.calendar.ortodox.iulian.model.Post.ULEI_VIN;
import static org.calendar.ortodox.iulian.model.TipicPost.setPostBranza;

public class DuminiciTriod {
    private final Map<Integer, String> map;

    public DuminiciTriod() {
        map = new HashMap<>();
        map.put(1, "<br/>Duminica Vameșului și Fariseului <br/> Ap. II Timotei 3, 10-15; Ev. Luca 18, 10-14. <br/> glas 1, voscri. 1");
        map.put(2, "<br/>Duminica Fiului Risipitor <br/> Ap. I Corinteni 6, 12-20; Ev. Luca 15, 11-32.<br/> glas 2, voscri. 2");
        map.put(3, "<br/>Duminica Înfricoșatei Judecăți <br/>" +
                "<span style=\"color:blue !important;font-style: italic;display: inline-block;font-weight: bolder;\"> Lasatul secului de carne </span>" +
                "<br/>Ap. I Corinteni 8, 8-13; 9, 1-2; Ev. Matei 25, 31-46.<br/> glas 3, voscri. 3");
        map.put(4, "<br/>Duminica Izgonirii lui Adam din Rai " +
                "<br/><span style=\"color:blue !important;font-style: italic;display: inline-block;font-weight: bolder;\">Lasatul secului de branza, oua si peste</span>" +
                "<br/>Ap. Romani 13, 11-36; 14, 1-4; Ev. Matei 6, 14-21. <br/> glas 4, voscri. 4");
        map.put(5, "<br/>Duminica I a Postului Mare (a Ortodoxiei)" +
                "<br/>Ap. Evrei 11, 24-26; 32-40; Ev. Ioan 1, 43-51. <br/> glas 5, voscri. 5");
        map.put(6, "<br/>Duminica II-a Postului Mare (a Sfântului Ierarh Grigorie Palama)" +
                "<br/>Ap. Evrei 1, 10-14; 2, 1-3; Evrei 7, 26-28; 8, 1-2.;" +
                "<br/>Ev. Marcu 2, 1-12; Ioan 10, 9-16; <br/> glas 6, voscri 6");
        map.put(7, "<br/>Duminica III-a Postului Mare (a Sfintei Cruci)" +
                "<br/>Ap. Evrei 4, 14-16; 5, 1-6. ; Ev. Marcu 8, 34-38; 9, 1; <br/> glas 7, voscri 7");
        map.put(8, "<br/>Duminica IV-a Postului Mare (a Sfintului Ioan Scararu)" +
                "<br/>Ap. Evrei 4, 13-20; Efeseni 5, 9-19.;" +
                "<br/>Ev. Marcu 9, 17-32; Matei 4, 25; 5, 1-13; <br/> glas 8, voscri 8");
        map.put(9, "<br/>Duminica V-a Postului Mare (a Sfintei Cuvioase Maria Egipteanca)" +
                "<br/>Ap. Evrei 9, 11-14; Galateni 3, 23-29.;" +
                "<br/>Ev. Marcu 10, 32-45; Luca 7, 36-50; glas 1, voscri 9");
        map.put(10, "<br/>Duminica VI-a Postului Mare (a Stalparilor)" +
                "<br/>Ap. Filipeni 4, 4-9. ; Ev. Ioan 12, 1-18. <br/> Toate ale praznicului.");
    }

    public String getByKey(Integer key) {
        return map.get(key);
    }

    public void setDuminiciTriod(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate sfPastiVechi) {
        DuminiciTriod duminiciTriod = new DuminiciTriod();
        ZiCalendar triod = ziCalendarMap.get(sfPastiVechi.minusWeeks(10));
        triod.setNume("<span style=\"color:blue !important;font-style: italic;display: inline-block;font-weight: bolder;\">Inceptul Triodului</span><br/>"
                + triod.getNume()
                + duminiciTriod.getByKey(1));
        for (int i = 1; i < 10; i++) {
            ZiCalendar duminica = ziCalendarMap.get(triod.getVeche().plusDays(i*7));
            duminica.setNume(duminica.getNume() + duminiciTriod.getByKey(i+1));
            if (i == 2) {
                setPostBranza(ziCalendarMap, duminica);
            }
            if (i == 9) {
                duminica.setNume("Intrarea Domnului Iisus Hristos in Ierusalim <br/>" + duminica.getNume());
            }
        }
        setPostTriod(ziCalendarMap, triod.getVeche(), sfPastiVechi);
    }

    public static void setPostTriod(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate triod, LocalDate sfPastiVechi) {
        ziCalendarMap.get(triod.plusWeeks(4).minusDays(1)).setPost(ULEI_VIN);
        ziCalendarMap.get(triod.plusWeeks(4)).setPost(ULEI_VIN);
        for (int i = 1; i < 6; i++) {
             ziCalendarMap.get(triod.plusWeeks(i+4).minusDays(1)).setPost(ULEI_VIN);
             ziCalendarMap.get(triod.plusWeeks(i+4)).setPost(ULEI_VIN);
        }

        ziCalendarMap.get(sfPastiVechi.minusDays(17)).setPost(CANONUL);
        ziCalendarMap.get(triod.plusWeeks(9)).setPost(ULEI_VIN); // Intrarea Domnului Iisus Hristos in Ierusalim
        ziCalendarMap.get(LocalDate.of(triod.getYear(), 3, 25)).setPost(PESTE);
        ziCalendarMap.get(sfPastiVechi.minusDays(1)).setPost(SAMBATA_MARE);
        ziCalendarMap.get(sfPastiVechi.minusDays(2)).setPost(PROHODUL);
        ziCalendarMap.get(sfPastiVechi.minusDays(3)).setPost(EVANGHELII);
    }
}
