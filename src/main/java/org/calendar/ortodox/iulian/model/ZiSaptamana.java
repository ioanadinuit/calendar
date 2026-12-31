package org.calendar.ortodox.iulian.model;

public enum ZiSaptamana {
    MONDAY("L"),
    TUESDAY("Ma"),
    WEDNESDAY("Mi"),
    THURSDAY("J"),
    FRIDAY("V"),
    SATURDAY("S"),
    SUNDAY("D");

    private String value;

    ZiSaptamana(String d) {
        value = d;
    }

    public String getValue() {
        return this.value;
    }
}
