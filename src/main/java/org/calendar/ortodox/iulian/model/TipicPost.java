package org.calendar.ortodox.iulian.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.calendar.ortodox.iulian.model.Post.BRANZA_OUA;
import static org.calendar.ortodox.iulian.model.Post.PESTE;
import static org.calendar.ortodox.iulian.model.Post.POST;
import static org.calendar.ortodox.iulian.model.Post.ULEI_VIN;

public class TipicPost {

    private static final String SEC_AP = "Lasatul secului pentru Postul Sfintilor Apostoli";
    private static final String SEC_ND = "Lasatul secului pentru Postul Nasterii Domnului";
    private static final String SEC_MD = "Lasatul secului pentru Postul Adormirii Maicii Domnului";

    private static final String START_AP = "Inceputul Postului Sfintilor Apostoli";
    private static final String START_ND = "Inceputul Postului Nasterii Domnului";
    private static final String START_MD = "Începutul Postului Adormirii Maicii Domnului";

    public static void setPostSaptamana(Map<LocalDate, ZiCalendar> ziCalendarMap, ZiCalendar duminica, Post post) {
        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(1));
        duminica.setPost(post);

        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(2));
        duminica.setPost(post);

        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(2));
        duminica.setPost(post);
    }

    public static void setPostBranza(Map<LocalDate, ZiCalendar> ziCalendarMap, ZiCalendar duminica) {
        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(2));
        duminica.setPost(BRANZA_OUA);

        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(2));
        duminica.setPost(BRANZA_OUA);

        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(2));
        duminica.setPost(BRANZA_OUA);

        duminica = ziCalendarMap.get(duminica.getVeche().plusDays(1));
        duminica.setPost(BRANZA_OUA);
    }

    public static void setDezlegareSaptamana(Map<LocalDate, ZiCalendar> ziCalendarMap, ZiCalendar duminica) {
        ziCalendarMap.get(duminica.getVeche().plusDays(2)).setPost(ULEI_VIN);
        ziCalendarMap.get(duminica.getVeche().plusDays(4)).setPost(ULEI_VIN);
        ziCalendarMap.get(duminica.getVeche().plusDays(6)).setPost(PESTE);
        ziCalendarMap.get(duminica.getVeche().plusDays(7)).setPost(PESTE);
    }

    /**
     * pana la intrarea Maicii Domnului in Biserica fara dezlegare
     * de la Sfantul Ignatie de pe 20 nu mai este dezlegare la peste
     * la postul Adormirii Maicii Domnului nu este dezlegare pana pe 6 la Schimbarea la Fata
     * @param ziCalendarMap
     * @param dataStart
     */
    public static void setPostNatereaDomnului(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate dataStart) {
        ZiCalendar ziCalendar = ziCalendarMap.get(dataStart);
        setNumeInceputPost(ziCalendar, SEC_ND);

        ziCalendar = ziCalendarMap.get(dataStart.plusDays(1));
        setNumeInceputPost(ziCalendar, START_ND);

        LocalDate secPost = LocalDate.of(dataStart.getYear(), dataStart.getMonth(), dataStart.getDayOfMonth());
        LocalDate startPost = secPost.plusDays(1);
        LocalDate dataFinal = LocalDate.of(dataStart.getYear(),  12, 25);

        while (dataStart.isBefore(dataFinal)) {
            if (isPestePostNastereaDomnului(ziCalendar)) {
                ziCalendar.setPost(PESTE);
            }
            if (isUleiSiVinPostNastereaDomnului(ziCalendar)) {
                ziCalendar.setPost(ULEI_VIN);
            }

            dataStart = dataStart.plusDays(1);
            ziCalendar = ziCalendarMap.get(dataStart);

        }
        ziCalendarMap.get(LocalDate.of(dataStart.getYear(), 12, 24)).setPost(POST);

        ZiCalendar odovanie = ziCalendarMap.get(LocalDate.of(dataStart.getYear(), 12, 28));
        while (odovanie != null) {
            if (List.of("L", "M", "V").contains(odovanie.getZiSaptamana())) {
                odovanie.setPost(ULEI_VIN);
            }
            odovanie = ziCalendarMap.get(odovanie.getVeche().plusDays(1));
        }
    }

    private static boolean isUleiSiVinPostNastereaDomnului(ZiCalendar ziCalendar) {
        return (ziCalendar.getZiSaptamana().equals(ZiSaptamana.SUNDAY.getValue()) && List.of(16, 17).contains(ziCalendar.getVeche().getDayOfMonth()))
                || (ziCalendar.getZiSaptamana().equals(ZiSaptamana.SATURDAY.getValue()) && List.of(16, 17, 18).contains(ziCalendar.getVeche().getDayOfMonth()))
                || List.of(ZiSaptamana.TUESDAY.getValue(), ZiSaptamana.THURSDAY.getValue()).contains(ziCalendar.getZiSaptamana());
    }

    private static boolean isPestePostNastereaDomnului(ZiCalendar ziCalendar) {
        return List.of(ZiSaptamana.SUNDAY.getValue(), ZiSaptamana.SATURDAY.getValue()).contains(ziCalendar.getZiSaptamana());
    }


    public static void setPostSfintiiApostoli(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate dataStart) {
        ZiCalendar ziCalendar = ziCalendarMap.get(dataStart);
        setNumeLasatSec(ziCalendar, SEC_AP);

        ziCalendar = ziCalendarMap.get(dataStart.plusDays(1));
        setNumeInceputPost(ziCalendar, START_AP);

        LocalDate post = LocalDate.of(dataStart.getYear(), dataStart.getMonth(), dataStart.getDayOfMonth());
        LocalDate dataFinal = LocalDate.of(dataStart.getYear(),  6, 29);
        setDezlegari(ziCalendarMap, post, dataFinal);
    }

    public static void setPostAdormireaMaiciiDomnului(Map<LocalDate, ZiCalendar> ziCalendarMap, int year) {
        ZiCalendar inceputPost = ziCalendarMap.get(LocalDate.of(year, 8, 1));
        setNumeLasatSec(inceputPost, START_MD);
        setNumeLasatSec(ziCalendarMap.get(inceputPost.getVeche().minusDays(1)), SEC_MD);
        while (inceputPost.getVeche().isBefore(LocalDate.of(year, 8, 15))) {
            inceputPost = ziCalendarMap.get(inceputPost.getVeche().plusDays(1));
            if (ZiSaptamana.SATURDAY.getValue().equals(inceputPost.getZiSaptamana())
                && inceputPost.getVeche().getDayOfMonth() - 1 > 3) {
                inceputPost.setPost(ULEI_VIN);
            }
            if (ZiSaptamana.SUNDAY.getValue().equals(inceputPost.getZiSaptamana())) {
                inceputPost.setPost(ULEI_VIN);
            }
        }
        ZiCalendar adormireaMaiciiDomnului = ziCalendarMap.get(LocalDate.of(year, 8, 15));
        if (adormireaMaiciiDomnului.getZiSaptamana().equals(ZiSaptamana.MONDAY.getValue())
                || adormireaMaiciiDomnului.getZiSaptamana().equals(ZiSaptamana.WEDNESDAY.getValue())
                || adormireaMaiciiDomnului.getZiSaptamana().equals(ZiSaptamana.FRIDAY.getValue())) {
            adormireaMaiciiDomnului.setPost(PESTE);
        }

        ZiCalendar odovanie = ziCalendarMap.get(LocalDate.of(year, 8, 16));

        LocalDate dayAfterOdovanie = LocalDate.of(year, 8, 24);
        while (odovanie.getVeche().isBefore(dayAfterOdovanie)) {
            if (odovanie.getZiSaptamana().equals(ZiSaptamana.MONDAY.getValue())
                    || odovanie.getZiSaptamana().equals(ZiSaptamana.WEDNESDAY.getValue())
                    || odovanie.getZiSaptamana().equals(ZiSaptamana.FRIDAY.getValue())) {
                odovanie.setPost(ULEI_VIN);
            }
            odovanie = ziCalendarMap.get(odovanie.getVeche().plusDays(1));
        }

    }

    private static void setDezlegari(Map<LocalDate, ZiCalendar> ziCalendarMap, LocalDate postStart, LocalDate dataFinal) {
        while (postStart.isBefore(dataFinal.minusWeeks(1))) {
            setDezlegareSaptamana(ziCalendarMap, ziCalendarMap.get(postStart));
            postStart = postStart.plusWeeks(1);
        }

        if (postStart.equals(dataFinal)) {
            setDezlegareSaptamana(ziCalendarMap, ziCalendarMap.get(postStart));
            ziCalendarMap.get(postStart).setPost(null);
        } else {
            postStart = postStart.minusWeeks(1);
            if (postStart.plusDays(2).isBefore(dataFinal)) {
                ziCalendarMap.get(postStart.plusDays(2)).setPost(ULEI_VIN);
            }
            if (postStart.plusDays(4).isBefore(dataFinal)) {
                ziCalendarMap.get(postStart.plusDays(4)).setPost(ULEI_VIN);
            }
            if (postStart.plusDays(6).isBefore(dataFinal)) {
                ziCalendarMap.get(postStart.plusDays(6)).setPost(PESTE);
            }
        }
    }

    private static void setNumeLasatSec(ZiCalendar zi, String nume) {
        zi.setNume(zi.getNume().replace(nume, ""));
        zi.setNume(zi.getNume() +
                "<span style=\"color:blue !important;font-style: italic;display: inline-block;font-weight: bolder;\">"
                + nume
                + "</span><br/>");
    }

    private static void setNumeInceputPost(ZiCalendar zi, String nume) {
        zi.setNume(zi.getNume().replace(nume, ""));
        if (!zi.getNume().endsWith("<br/>")) {
            zi.setNume(zi.getNume() + "<br/>");
        }
        zi.setNume(zi.getNume() +
                "<span style=\"color:blue !important;font-style: italic;display: inline-block;font-weight: bolder;\">"
                + nume
                + "</span><br/>");
    }

}
