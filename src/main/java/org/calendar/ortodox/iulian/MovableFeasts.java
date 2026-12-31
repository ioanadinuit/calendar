package org.calendar.ortodox.iulian;

import static java.util.Map.entry;

import java.time.MonthDay;
import java.util.Map;

/** Feasts and notes tied to Pascha (key = days from Pascha) and the fast openings with a fixed date. */
final class MovableFeasts {

    /** The name is empty when the Sunday of that day already carries it. */
    record Feast(Rank rank, String name) {
    }

    static final Map<Integer, Feast> BY_DAYS_FROM_PASCHA = Map.ofEntries(
            entry(-48, new Feast(Rank.NONE, "Începutul Postului Sfintelor Paști")),
            entry(-17, new Feast(Rank.NONE, "Canonul Mare al Sf. Andrei Criteanul")),
            entry(-8, new Feast(Rank.NONE, "Sâmbăta lui Lazăr")),
            entry(-7, new Feast(Rank.GREAT, "")),
            entry(-3, new Feast(Rank.NONE, "Sfânta și Marea Joi — Cele 12 Evanghelii")),
            entry(-2, new Feast(Rank.NONE, "Sfânta și Marea Vineri — Prohodul Domnului")),
            entry(-1, new Feast(Rank.NONE, "Sfânta și Marea Sâmbătă")),
            entry(0, new Feast(Rank.GREAT, "")),
            entry(1, new Feast(Rank.GREAT, "Sfintele Paști — Luni în Săptămâna Luminată")),
            entry(2, new Feast(Rank.GREAT, "Sfintele Paști — Marți în Săptămâna Luminată")),
            entry(3, new Feast(Rank.GREAT, "Sfintele Paști — Miercuri în Săptămâna Luminată")),
            entry(4, new Feast(Rank.GREAT, "Sfintele Paști — Joi în Săptămâna Luminată")),
            entry(5, new Feast(Rank.GREAT, "Sfintele Paști — Izvorul Tămăduirii")),
            entry(6, new Feast(Rank.GREAT, "Sfintele Paști — Sâmbătă în Săptămâna Luminată")),
            entry(7, new Feast(Rank.GREAT, "")),
            entry(24, new Feast(Rank.RED, "Înjumătățirea Praznicului")),
            entry(31, new Feast(Rank.NONE, "Odovania Înjumătățirii Praznicului")),
            entry(38, new Feast(Rank.NONE, "Odovania Praznicului Învierii Domnului")),
            entry(39, new Feast(Rank.GREAT, "ÎNĂLȚAREA DOMNULUI")),
            entry(47, new Feast(Rank.NONE, "Odovania Praznicului Înălțării Domnului")),
            entry(49, new Feast(Rank.GREAT, "")),
            entry(50, new Feast(Rank.GREAT, "SFÂNTA TREIME")),
            entry(55, new Feast(Rank.NONE, "Odovania Praznicului Pogorârii Sfântului Duh")),
            entry(56, new Feast(Rank.NONE, "Lăsatul secului pentru Postul Sfinților Apostoli")),
            entry(57, new Feast(Rank.NONE, "Începutul Postului Sfinților Apostoli")));

    static final Map<MonthDay, String> FAST_OPENINGS = Map.of(
            MonthDay.of(7, 31), "Lăsatul secului pentru Postul Adormirii Maicii Domnului",
            MonthDay.of(8, 1), "Începutul Postului Adormirii Maicii Domnului",
            MonthDay.of(11, 15), "Începutul Postului Nașterii Domnului");

    private MovableFeasts() {
    }
}
