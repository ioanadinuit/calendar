package org.calendar.ortodox.iulian.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.calendar.ortodox.iulian.model.ZiSaptamana.SUNDAY;

public class DuminiciOctoih {

    private final Map<Integer, String> map;

    public DuminiciOctoih() {
        map = new HashMap<>();
        map.put(1, "Duminica dinaintea Botezului Domnului<br/>" +
                "Ap. II Timotei 4, 5-8, 4-7; Ev. Marcu 1, 1-8; glas 7, voscri 10<br/>");
        map.put(2, "Duminica după Botezul Domnului <br/> (Începutul propovăduirii Domnului)" +
                "<br/>Ap. Efeseni 4, 7-13; Ev. Matei 4, 12-17. glas 8, voscri 11.<br/>");
        map.put(3, "Duminica I după Cincizecime (a tuturor Sfinţilor) <br/>" +
                "Ap. Evrei 11, 33-39; Ev. Matei 10, 32-33, 37-38; 19,27-30.;<br/>" +
                "glas 8, voscri 1<br/>");
        map.put(4, "Duminica a II-a după Cincizecime (Chemarea primilor Apostoli),<br/>" +
                "Ap. Romani 2, 10-16.; Ev. Matei 4, 18-32.;<br/>" +
                "glas 1, voscri 2<br/>");
        map.put(5, "Duminica a III-a după Cincizecime (Împotriva iubiriide argint)<br/>" +
                "Ap. Romani 5, 1-10.; Ev. Matei 6, 22-33.;<br/>" +
                "glas 2, voscri 3<br/>");
        map.put(6, "Duminica a IV-a după Cincizecime (Vindecarea slugii sutaşului)<br/>" +
                "Ap. Romani 7, 18-23; Ev. Matei 8, 5-13.; " +
                "glas 3,voscri 4.<br/>");
        map.put(7, "Duminica a V-a după Cincizecime (Vindecarea celor doi îndrăciţi din ţinutul Gadarenilor)<br/>" +
                "Ap. Romani 10, 1-10.; Ev. Matei 8, 28-34; 9, 1.; " +
                "glas 4, voscri 5.<br/>");
        map.put(8, "Duminica a VI-a după Cincizecime (Vindecarea slăbănogului din Capernaum)<br/>" +
                "Ap. Romani 12, 6-14.; Ev. Matei 9, 1-8.; " +
                "glas 5, voscri 6.<br/>");
        map.put(9, "Duminica a VII-a după Cincizecime (Vindecarea a doi orbi şi a unui mut din Capernaum)<br/>" +
                "Ap. Romani 15, 1-7.; Ev. Matei 9, 27-35.; " +
                "glas 6, voscri 7<br/>");
        map.put(10, "Duminica a VIII-a după Cincizecime (Înmulţirea pâinilor)<br/>" +
                "Ap. I Corinteni 1, 10-17 si I Corinteni 1, 10-17 si Evrei 13, 7-16;<br/>" +
                "Ev. Matei 14, 14-22; Ioan 17, 1-13; " +
                "glas 7, voscri 8.<br/>");
        map.put(11, "Duminica a IX-a după Cincizecime <br/>(a Sf. Părinți de la primele șase Sinoade Ecumenice)<br/>" +
                "(Umblarea pe mare. Potolirea furtunii)<br/>" +
                "Ap. I Corinteni 3, 9-17.; Ev. Matei 14, 22-34.; " +
                "glas 8,voscri 9.);<br/>");
        map.put(12, "Duminica a X-a după Cincizecime (Vindecarea lunaticului)<br/>" +
                "Ap. I Corinteni 4, 9-16.; Ev. Matei 17, 14-23.; " +
                "glas 1,voscri 10.<br/>");
        map.put(13, "Duminica a XI-a după Cincizecime (Pilda datornicului nemilostiv)<br/>" +
                "Ap. I Corinteni 9, 2-12.; Ev. Matei 18, 23-35.; " +
                "glas 2,voscri 11.<br/>");
        map.put(14, "Duminica a XII-a după Cincizecime (Tânărul bogat)<br/>" +
                "Ap. I Corinteni 15, 1-11 si Filipeni 2, 5-11;<br/>" +
                "Ev. Matei 19, 16-26 si Ioan 10, 38-42; 11, 27-28; " +
                "glas 3, voscri 1.<br/>");
        map.put(15, "Duminica a XIII-a după Cincizecime (Pilda lucrătorilorviei)<br/>" +
                "Ap. I Corinteni 16, 13-24.; Ev. Matei 21, 33-44.; " +
                "glas 4, voscri 2.<br/>");
        map.put(16, "Duminica a XIV-a după Cincizecime (Nunta fiului de împărat)<br/>" +
                "Ap. II Corinteni 1, 21-24, 2, 1-4.; Ev. Matei 22, 1-14.;<br/>" +
                "glas 5, voscri 3<br/>");
        map.put(17, "Duminica a XV-a după Rusalii (Cea mai mare poruncă din Lege)<br/>" +
                "Ap. II Corinteni 4, 6-15; Ev. Matei 22, 35-46;<br/>" +
                "glas 5, voscri 3<br/>");
        map.put(18, "Duminica   Inaltarii Sfintei Cruci<br/>" +
                "Ap. Galateni 6, 11-18; 3, 23-29; Ev. Ioan 3, 13-17; 18,3-11;<br/>" +
                "glas 6, voscr 4 <br/>");
        map.put(19,  "Duminica a XVII-a după Rusalii (a Canaanencei)<br/>" +
                "Ap. II Corinteni 6, 16-18; 7, 1; Ev. Matei 15, 21-28" +
                "glas 7,voscri 5.<br/>");
        map.put(20, "Duminica dupa Inaltarea Sfintei Cruci<br/>" +
                "Ap. Galateni 2, 16-20.; Ev. Marcu 8, 34-9, 1. " +
                "glas 7,voscri 5.<br/>");
        map.put(21, "Duminica a XVIII-a după Cincizecime (Pescuireaminunată)<br/>" +
                "Ap. II Corinteni 9, 6-11.; Ev. Luca 4, 1-11.; " +
                "glas 8,voscri 6<br/>");
        map.put(22, "Duminica a XIX-a după Cincizecime<br/>" +
                "(Predica de pe Munte. Iubirea vrăjmaşilor)<br/>" +
                "Ap. II Corinteni 11, 31-33; 12, 1-9.; Ev. Luca 6, 31-36.; " +
                "glas 1, voscri 7.<br/>");
        map.put(23, "Duminica a XX-a după Cincizecime<br/>" +
                "(Învierea fiului văduvei din Nain)<br/>" +
                "Ap. Galateni 1, 11-19.; Ev. Luca 7, 11-16.; " +
                "glas 2,voscri 8.<br/>");
        map.put(24, "Duminica a XXI-a după Cincizecime (Pildasemănătorului)<br/>" +
                "Ap. Galateni 2, 16-20 si Evrei 8, 7-16;<br/>" +
                "Ev. Luca 8, 5-15 si Ioan 17, 1-13; " +
                "glas 3, voscri 9<br/>");
        map.put(25, "Duminica a XXIII-a după Cincizecime<br/>" +
                "(Vindecarea demonizatului din ținutul Gherghesenilor)<br/>" +
                "Ap. Efeseni 2, 4-10; Ev. Luca 8, 26-36; " +
                "glas 4, voscr 10<br/>");
        map.put(26, "Duminica a XXIV-a după Cincizecime (Învierea fiiceilui Iair)<br/>" +
                "Ap. Efeseni 2, 14-22.; Ev. Luca 8, 41-56.; " +
                "glas 5,voscri 11.<br/>");
        map.put(27, "Duminica a XXII-a după Cincizecime (Bogatul nemilostiv și săracul Lazăr)<br/>" +
                "Ap. Galateni 6, 11-18, Ev. Luca XVI, 19-31,<br/>" +
                "glas 6,voscri 1.<br/>");
       map.put(28, "Duminica a XXV-a după Cincizecime (Pilda Samarineanului milostiv)<br/>" +
               "Ap. Efeseni 4, 1-7 si Evrei 7, 26;<br/>" +
               "Ev. Luca 10, 25-37 si Ioan 10, 9-16; " +
               "glas 7, voscri 2.<br/>");
       map.put(29, "Duminica a XXVI-a după Cincizecime<br/>" +
               "(Pilda bogatului căruia i-a rodit ţarina)<br/>" +
               "Ap. Efeseni 5, 8-19 si Galateni 5, 22-26l 6, 1-2;<br/>" +
               "Ev. Luca 12, 16-21 si Matei 11, 27-30. " +
               "glas 8. voscr.3<br/>");
       map.put(30, "Duminica a XXX-a după Cincizecime<br/>" +
               "(Dregătorul bogat. Păzireaporuncilor)<br/>" +
               "Ap. Coloseni 3, 12-16. Ev. Luca 18, 18-27. " +
               "glas 1, voscri 4.<br/>");
       map.put(31, "Duminica a XXVII-a după Rusalii (Tămăduirea femeiigârbove)<br/>" +
                "Ap. Efeseni 6, 10-17, Ev. Luca 13, 10-17, " +
               "glas 3,voscri 6.<br/>");
       map.put(32, "Duminica a XXVIII-a după Cincizecime (a SfințilorStrămoși)<br/>" +
              "Ap. Coloseni 3, 4-11, Ev. Luca 14, 16-24, " +
               "glas 4, voscri 7.<br/>");
       map.put(33, "Duminica dinaintea Nasterii Domnului Iisus Hristos<br/>" +
               "Ap. Evrei 11, 9-10; 32-40. Ev. Matei 1, 1-24. " +
               "glas 5,voscri 8.<br/>");
       map.put(34, "Duminica după Nașterea Domnului <br/>" +
               "(a Sfinților Iosif Logodnicul, David Prorocul și Iacob, ruda Domnului. Fuga în Egipt)<br/>" +
               "Ap. Galateni 1, 11-19, Ev. Matei 2, 13-23, " +
               "glas 6,voscri 9.<br/>");
    }

    public void setDuminiciOctoih(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate sfPastiVechi) {
        ZiCalendar startTriod = ziCalendarMap.get(sfPastiVechi.minusWeeks(10));
        ZiCalendar startOctoih = ziCalendarMap.get(sfPastiVechi.plusWeeks(8));

        ZiCalendar ziAn = ziCalendarMap.get(LocalDate.of(2026, 01, 01)); // se foloseste data pe stil nou!
        int i = 0;

        while (ziAn.getVeche().isBefore(startTriod.getVeche())) {
            if (ziAn.getZiSaptamana().equals(SUNDAY.getValue())) {
                ZiCalendar duminica = ziCalendarMap.get(ziAn.getVeche());
                duminica.setNume(map.get(++i) + duminica.getNume());
                ziAn = ziCalendarMap.get(duminica.getVeche().plusWeeks(1));
            } else {
                ziAn = ziCalendarMap.get(ziAn.getVeche().plusDays(1));
            }
        }

        while (i < 34) {
            startOctoih.setNume(map.get(++i) + startOctoih.getNume() + "<br/>");
            startOctoih = ziCalendarMap.get(startOctoih.getVeche().plusWeeks(1));
        }
    }
}
