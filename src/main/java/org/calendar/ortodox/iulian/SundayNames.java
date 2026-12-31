package org.calendar.ortodox.iulian;

/** Names and readings of the Sundays of the year. */
final class SundayNames {

    /** A fixed feast of the Lord that falls on a Sunday: the Sunday keeps the feast's readings. */
    static final Sunday ON_CROSS = new Sunday("Duminica Înălțării Sfintei Cruci",
            "Ap. 1 Corinteni 1, 18-24; Ev. Ioan 19, 6-11, 13-20, 25-28, 30-35");
    static final Sunday ON_NATIVITY = new Sunday("Duminica Nașterii Domnului",
            "Ap. Galateni 4, 4-7; Ev. Matei 2, 1-12");
    static final Sunday ON_THEOPHANY = new Sunday("Duminica Botezului Domnului",
            "Ap. Tit 2, 11-14; 3, 4-7; Ev. Matei 3, 13-17");
    static final Sunday BEFORE_CROSS = new Sunday("Duminica dinaintea Înălțării Sfintei Cruci",
            "Ap. Galateni 6, 11-18; Ev. Ioan 3, 13-17");
    static final Sunday AFTER_CROSS = new Sunday("Duminica după Înălțarea Sfintei Cruci",
            "Ap. Galateni 2, 16-20; Ev. Marcu 8, 34-38; 9, 1");
    static final Sunday BEFORE_NATIVITY = new Sunday(
            "Duminica dinaintea Nașterii Domnului (a Sf. Părinți după trup ai Domnului)",
            "Ap. Evrei 11, 9-10; 32-40; Ev. Matei 1, 1-25");
    static final Sunday AFTER_NATIVITY = new Sunday("Duminica după Nașterea Domnului (Fuga în Egipt)",
            "Ap. Galateni 1, 11-19; Ev. Matei 2, 13-23");
    static final Sunday BEFORE_THEOPHANY = new Sunday("Duminica dinaintea Botezului Domnului",
            "Ap. II Timotei 4, 5-8; Ev. Marcu 1, 1-8");
    static final Sunday AFTER_NATIVITY_BEFORE_THEOPHANY = new Sunday(
            "Duminica după Nașterea Domnului și dinaintea Botezului Domnului",
            "Ap. II Timotei 4, 5-8; Ev. Marcu 1, 1-8");
    static final Sunday AFTER_THEOPHANY = new Sunday(
            "Duminica după Botezul Domnului (Începutul propovăduirii Domnului)",
            "Ap. Efeseni 4, 7-13; Ev. Matei 4, 12-17");

    /** Sundays from 10 weeks before Pascha (index 0) to Pentecost (index 17). */
    private static final Sunday[] PASCHAL = {
        new Sunday("Duminica a XXXIII-a după Rusalii (a Vameșului și a Fariseului) — Începutul Triodului",
                "Ap. II Timotei 3, 10-15; Ev. Luca 18, 10-14"),
        new Sunday("Duminica a XXXIV-a după Rusalii (a Fiului Risipitor)",
                "Ap. I Corinteni 6, 12-20; Ev. Luca 15, 11-32"),
        new Sunday("Duminica a XXXV-a după Rusalii (a Înfricoșătoarei Judecăți) — Lăsatul secului de carne",
                "Ap. I Corinteni 8, 8-13; 9, 1-2; Ev. Matei 25, 31-46"),
        new Sunday("Duminica a XXXVI-a după Rusalii (a Izgonirii lui Adam din Rai) — Lăsatul secului de brânză, ouă și pește",
                "Ap. Romani 13, 11-14; 14, 1-4; Ev. Matei 6, 14-21"),
        new Sunday("Duminica I a Postului Mare (a Ortodoxiei)",
                "Ap. Evrei 11, 24-26; 32-40; Ev. Ioan 1, 43-51"),
        new Sunday("Duminica a II-a a Postului Mare (a Sf. Ierarh Grigorie Palama)",
                "Ap. Evrei 1, 10-14; 2, 1-3; Ev. Marcu 2, 1-12"),
        new Sunday("Duminica a III-a a Postului Mare (a Sfintei Cruci)",
                "Ap. Evrei 4, 14-16; 5, 1-6; Ev. Marcu 8, 34-38; 9, 1"),
        new Sunday("Duminica a IV-a a Postului Mare (a Sf. Ioan Scărarul)",
                "Ap. Evrei 6, 13-20; Ev. Marcu 9, 17-32"),
        new Sunday("Duminica a V-a a Postului Mare (a Cuvioasei Maria Egipteanca)",
                "Ap. Evrei 9, 11-14; Ev. Marcu 10, 32-45"),
        new Sunday("Duminica a VI-a a Postului Mare (a Floriilor) — Intrarea Domnului în Ierusalim",
                "Ap. Filipeni 4, 4-9; Ev. Ioan 12, 1-18. Toate ale praznicului"),
        new Sunday("Învierea Domnului — Sfintele Paști. Începutul Penticostarului",
                "Ap. Fapte 1, 1-8; Ev. Ioan 1, 1-17. Toate ale praznicului"),
        new Sunday("Duminica I după Paști (a Sf. Ap. Toma)", "Ap. Fapte 5, 12-20; Ev. Ioan 20, 19-31"),
        new Sunday("Duminica a II-a după Paști (a Mironosițelor)",
                "Ap. Fapte 6, 1-7; Ev. Marcu 15, 43-47; 16, 1-8"),
        new Sunday("Duminica a III-a după Paști (a Slăbănogului)", "Ap. Fapte 9, 32-42; Ev. Ioan 5, 1-15"),
        new Sunday("Duminica a IV-a după Paști (a Samarinencei)", "Ap. Fapte 11, 19-30; Ev. Ioan 4, 5-42"),
        new Sunday("Duminica a V-a după Paști (a Orbului din naștere)",
                "Ap. Fapte 16, 16-34; Ev. Ioan 9, 1-38"),
        new Sunday("Duminica a VI-a după Paști (a Sf. Părinți de la Sinodul I Ecumenic)",
                "Ap. Fapte 20, 16-18; 28-36; Ev. Ioan 17, 1-13"),
        new Sunday("Pogorârea Sfântului Duh (Cincizecimea, Rusaliile)",
                "Ap. Fapte 2, 1-11; Ev. Ioan 7, 37-53; 8, 12. Toate ale praznicului")
    };

    /** Index = number of the Sunday after Pentecost: {theme, Apostle, Gospel}. */
    private static final String[][] AFTER_PENTECOST = {
        {},
        {"a Tuturor Sfinților", "Evrei 11, 33-40; 12, 1-2", "Matei 10, 32-33; 37-38; 19, 27-30"},
        {"Chemarea primilor Apostoli", "Romani 2, 10-16", "Matei 4, 18-23"},
        {"Despre grijile vieții", "Romani 5, 1-10", "Matei 6, 22-33"},
        {"Vindecarea slugii sutașului", "Romani 6, 18-23", "Matei 8, 5-13"},
        {"Vindecarea celor doi îndrăciți din ținutul Gadarenilor", "Romani 10, 1-10", "Matei 8, 28-34; 9, 1"},
        {"Vindecarea slăbănogului din Capernaum", "Romani 12, 6-14", "Matei 9, 1-8"},
        {"Vindecarea a doi orbi și a unui mut din Capernaum", "Romani 15, 1-7", "Matei 9, 27-35"},
        {"Înmulțirea pâinilor", "I Corinteni 1, 10-17", "Matei 14, 14-22"},
        {"Umblarea pe mare. Potolirea furtunii", "I Corinteni 3, 9-17", "Matei 14, 22-34"},
        {"Vindecarea lunaticului", "I Corinteni 4, 9-16", "Matei 17, 14-23"},
        {"Pilda datornicului nemilostiv", "I Corinteni 9, 2-12", "Matei 18, 23-35"},
        {"Tânărul bogat", "I Corinteni 15, 1-11", "Matei 19, 16-26"},
        {"Pilda lucrătorilor viei", "I Corinteni 16, 13-24", "Matei 21, 33-44"},
        {"Pilda nunții fiului de împărat", "II Corinteni 1, 21-24; 2, 1-4", "Matei 22, 1-14"},
        {"Cea mai mare poruncă din Lege", "II Corinteni 4, 6-15", "Matei 22, 35-46"},
        {"Pilda talanților", "II Corinteni 6, 1-10", "Matei 25, 14-30"},
        {"a Cananeencei", "II Corinteni 6, 16-18; 7, 1", "Matei 15, 21-28"},
        {"Pescuirea minunată", "II Corinteni 9, 6-11", "Luca 5, 1-11"},
        {"Predica de pe munte. Iubirea vrăjmașilor", "II Corinteni 11, 31-33; 12, 1-9", "Luca 6, 31-36"},
        {"Învierea fiului văduvei din Nain", "Galateni 1, 11-19", "Luca 7, 11-16"},
        {"Pilda semănătorului; a Sf. Părinți de la Sinodul VII Ecumenic", "Galateni 2, 16-20", "Luca 8, 5-15"},
        {"Bogatul nemilostiv și săracul Lazăr", "Galateni 6, 11-18", "Luca 16, 19-31"},
        {"Vindecarea demonizatului din ținutul Gherghesenilor", "Efeseni 2, 4-10", "Luca 8, 26-36"},
        {"Învierea fiicei lui Iair", "Efeseni 2, 14-22", "Luca 8, 41-56"},
        {"Pilda samarineanului milostiv", "Efeseni 4, 1-7", "Luca 10, 25-37"},
        {"Pilda bogatului căruia i-a rodit țarina", "Efeseni 5, 9-19", "Luca 12, 16-21"},
        {"Tămăduirea femeii gârbove", "Efeseni 6, 10-17", "Luca 13, 10-17"},
        {"a Sfinților Strămoși; Pilda celor poftiți la cină", "Coloseni 3, 4-11", "Luca 14, 16-24"},
        {"Vindecarea celor zece leproși", "Coloseni 1, 12-18", "Luca 17, 12-19"},
        {"Dregătorul bogat. Păzirea poruncilor", "Coloseni 3, 12-16", "Luca 18, 18-27"},
        {"Vindecarea orbului din Ierihon", "I Timotei 1, 15-17", "Luca 18, 35-43"},
        {"a lui Zaheu", "I Timotei 4, 9-15", "Luca 19, 1-10"}
    };

    private static final String[] ROMAN = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII", "XIII", "XIV", "XV", "XVI", "XVII", "XVIII", "XIX", "XX", "XXI", "XXII", "XXIII", "XXIV", "XXV", "XXVI", "XXVII", "XXVIII", "XXIX", "XXX", "XXXI", "XXXII"};

    static final String SIX_COUNCILS = " și a Sf. Părinți de la cele șase Sinoade Ecumenice";

    private SundayNames() {
    }

    /** weeksFromPascha: -10 (Publican and Pharisee) … 7 (Pentecost). */
    static Sunday paschal(int weeksFromPascha) {
        return PASCHAL[weeksFromPascha + 10];
    }

    static Sunday afterPentecost(int number) {
        String[] row = AFTER_PENTECOST[number];
        String ordinal = number == 1 ? "I" : "a " + ROMAN[number] + "-a";
        return new Sunday("Duminica " + ordinal + " după Rusalii (" + row[0] + ")",
                "Ap. " + row[1] + "; Ev. " + row[2]);
    }
}
