package org.calendar.ortodox.iulian.dates;

import org.calendar.ortodox.iulian.model.DuminiciOctoih;
import org.calendar.ortodox.iulian.model.DuminiciPenticostar;
import org.calendar.ortodox.iulian.model.DuminiciTriod;
import org.calendar.ortodox.iulian.model.Sarbatoare;
import org.calendar.ortodox.iulian.model.ZiCalendar;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.calendar.ortodox.iulian.model.Post.HARTI;
import static org.calendar.ortodox.iulian.model.TipicPost.setPostAdormireaMaiciiDomnului;
import static org.calendar.ortodox.iulian.model.TipicPost.setPostNatereaDomnului;
import static org.calendar.ortodox.iulian.model.TipicPost.setPostSaptamana;
import static org.calendar.ortodox.iulian.model.TipicPost.setPostSfintiiApostoli;

public class SfintelePasti {
    private LocalDate sfPastiNou;
    private LocalDate sfPastiVechi;

    public SfintelePasti(final LocalDate sfPastiNou) {
        this.sfPastiNou = sfPastiNou;
        this.sfPastiVechi = sfPastiNou.minusDays(13);
    }

    public List<ZiCalendar> genereazaSarbatoriSfPasti(List<ZiCalendar> ziCalendarList) {
        Map<LocalDate, ZiCalendar> ziCalendarMap = new LinkedHashMap<>();
        ziCalendarList.forEach(zi -> ziCalendarMap.put(zi.getVeche(), zi));

        ZiCalendar sfPasti = ziCalendarMap.get(sfPastiVechi);
        setPostSaptamana(ziCalendarMap, sfPasti, HARTI);
        sfPasti.setSarbatoare(Sarbatoare.IMPARATEASCA);
        sfPasti.setNume("Invierea Domnului nostru Iisus Hirstos; Sfintele Pasti "
                + "<br/> Inceputul Penticostarului<br/>" + sfPasti.getNume()
                + "<br/> Duminica Invierii Domnului Iisus Hristos  - a Sfintelor Pasti"
                + "<br/> Ap. Fapte 1, 1-8; Ioan 1, 1-17. Toate ale praznicului");
        for (int i = 1; i < 8; i++) {
            ZiCalendar ziSaptInviere = ziCalendarMap.get(sfPasti.getVeche().plusDays(i));
            ziSaptInviere.setSarbatoare(Sarbatoare.IMPARATEASCA);
            ziSaptInviere.setNume("Sfintele Pasti <br/>" + ziSaptInviere.getNume());
        }

        new DuminiciTriod().setDuminiciTriod(ziCalendarMap, sfPastiVechi);
        new DuminiciPenticostar().setDuminiciPenticostar(ziCalendarMap, sfPastiVechi);
        new DuminiciOctoih().setDuminiciOctoih(ziCalendarMap, sfPastiVechi);

        setPostSfintiiApostoli(ziCalendarMap, sfPastiVechi.plusWeeks(8));
        setPostNatereaDomnului(ziCalendarMap, LocalDate.of(sfPastiVechi.getYear(), 11, 14));
        setPostAdormireaMaiciiDomnului(ziCalendarMap, sfPasti.getVeche().getYear());

        return ziCalendarMap.values().stream().collect(Collectors.toList());
    }
}
