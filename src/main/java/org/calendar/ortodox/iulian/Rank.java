package org.calendar.ortodox.iulian;

/** How a day is marked in the first column of the calendar sheet. */
public enum Rank {
    NONE(""),
    /** Black cross: no change to the fast. */
    BLACK("†"),
    /** Red cross: oil on a fast day. */
    RED("†)"),
    /** Great feast: fish on a fast day. */
    GREAT("(†)");

    private final String mark;

    Rank(String mark) {
        this.mark = mark;
    }

    public String mark() {
        return mark;
    }

    /** Reads a sheet cell such as "(†)", "(†)|†)", "†)", "†" or 0. */
    public static Rank fromSheet(String cell) {
        String value = cell.trim();
        if (value.startsWith("(†)")) return GREAT;
        if (value.equals("†)")) return RED;
        if (value.equals("†")) return BLACK;
        if (value.isEmpty() || value.equals("0") || value.equals("0.0")) return NONE;
        throw new IllegalArgumentException("Valoare neadmisă în prima coloană: " + cell);
    }
}
