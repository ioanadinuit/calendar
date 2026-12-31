package org.calendar.ortodox.iulian.model;

import java.util.Arrays;

public enum Sarbatoare {
    NONE("0.0"),
    IMPARATEASCA("(†)"),
    SFINTI("†)"),
    DUBLA("(†)|†)"),
    MONAHICEASCA("†");

    private String value;

    Sarbatoare(String value) {
        this.value = value;
    }

    public static Sarbatoare fromValue(String value) {
        return Arrays.asList(Sarbatoare.values())
                .stream()
                .filter(s -> s.value.equals(value.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Valoare neadmisa: " + value));
    }

    public String getValue() {
        return this.value;
    }

}
