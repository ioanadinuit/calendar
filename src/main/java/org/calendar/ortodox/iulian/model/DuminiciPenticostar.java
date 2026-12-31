package org.calendar.ortodox.iulian.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.calendar.ortodox.iulian.model.TipicPost.setPostSaptamana;

public class DuminiciPenticostar {
    public static final String SFINTELE_PASTI_TITLU = "Invierea Domnului Iisus Hristos; Sfintele Pasti<br/>Inceputul Penticostarului";
    public static final String SFINTELE_PASTI_EVANGHELIE = "Ap. Fapte 1, 1-8.; Ioan 1, 1-17. Toate ale praznicului.";

    private final Map<Integer, String> map;

    public DuminiciPenticostar() {
        map = new HashMap<>();
        map.put(1, "<br/>Duminica a I-a după Paști, a Sfântului Toma"
                + "<br/> Ap. Fapte 5, 12-20; Ev. Ioan 20, 19-31; <br/> glas 1, voscri 1");
        map.put(2, "<br/>Duminica a II-a după Paști, a Sfântelor Mironosite"
                + "<br/> Ap. Fapte 6, 1-7; Ev. Marcu 15, 43-72; 16, 1-8; <br/> glas 2, voscri 4");
        map.put(3, "<br/>Duminica a III-a după Paști, a Slabanogului"
                + "<br/> Ap. Fapte 9, 32-42; Ev. Ioan 5, 1-15; <br/> glas 3, voscri 5");
       map.put(4, "<br/>Duminica a IV-a după Paști, a Samarinencei"
                + "<br/> Ap. Fapte 11, 19-30; Ev. Ioan 4, 5-42; <br/> glas 4, voscri 7");
       map.put(5, "<br/>Duminica a V-a după Paști, a Orbului din nastere"
                + "<br/> Ap. Fapte 16, 16-34; Ev. Ioan 9, 1-38; <br/> glas 5, voscri 8");
       map.put(6, "<br/>Duminica a VI-a după Paști,<br/> a A Sfintilor Parinti de la Soborul I Ecumenic"
                + "<br/> Ap. Fapte 20, 16-17; Ev. Ioan 17, 1-13; <br/> glas 6, voscri 10");
       map.put(7, "<br/>Duminica Pogorarii Sfantului Duh; a Cincizecimii"
                + "<br/> Ap. Fapte 2, 1-11; Ev. Ioan 7, 37-53; <br/> si Ev. utreniei: Ioan 20, 19-23 glasul praznicului");
    }

    public String getByKey(Integer key) {
        return map.get(key);
    }

    public void setDuminiciPenticostar(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate sfPasti) {
        DuminiciPenticostar duminiciPenticostar = new DuminiciPenticostar();
        ziCalendarMap.get(sfPasti.plusDays(8)).setPost(Post.ULEI_VIN);
        ziCalendarMap.get(sfPasti.plusDays(10)).setPost(Post.ULEI_VIN);
        ziCalendarMap.get(sfPasti.plusDays(12)).setPost(Post.ULEI_VIN);
        ZiCalendar duminica = ziCalendarMap.get(sfPasti.plusDays(7));
        duminica.setNume("Duminica Tomei<br>" + duminica.getNume() + duminiciPenticostar.getByKey(1));
        for (int i = 2; i < 8; i++) {
            duminica = ziCalendarMap.get(sfPasti.plusDays(i*7));
            duminica.setNume(duminica.getNume() + duminiciPenticostar.getByKey(i));
            setPostSaptamana(ziCalendarMap, duminica, Post.ULEI_VIN);
        }
        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(1));
        duminica.setNume("Sfanta Treime <br/>" + duminica.getNume());
        duminica.setSarbatoare(Sarbatoare.IMPARATEASCA);
        setPostSaptamana(ziCalendarMap, ziCalendarMap.get(duminica.getVeche().minusDays(1)), Post.HARTI);
    }


}
