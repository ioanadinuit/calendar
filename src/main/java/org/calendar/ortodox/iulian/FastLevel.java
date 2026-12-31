package org.calendar.ortodox.iulian;

/** What a day allows, from the strictest to no fast at all. */
public enum FastLevel {
    /** Beheading of St John and Exaltation of the Cross: always written out. */
    BLACK_FAST("(post negru)"),
    /** Eves of Nativity and Theophany: always written out. */
    FAST_DAY("(post)"),
    /** No oil, no fish: left blank, as in the printed calendars. */
    STRICT(""),
    OIL("(ulei și vin)"),
    FISH("(pește)"),
    DAIRY("(brânză, ouă, pește)"),
    FAST_FREE("(harți)"),
    NONE("");

    private final String label;

    FastLevel(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    /** True when a feast may ease it. */
    public boolean canBeEased() {
        return this == STRICT || this == OIL;
    }
}
