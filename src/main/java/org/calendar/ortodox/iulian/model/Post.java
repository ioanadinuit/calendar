package org.calendar.ortodox.iulian.model;

public enum Post {
    HARTI("(Harti)"),
    ULEI_VIN("(ulei si vin)"),
    PESTE("(peste)"),
    BRANZA_OUA("(branza, oua, peste)"),
    EVANGHELII("(Cele 12 Evanghelii)"),
    CANONUL("(Canonul Mare al Sf Andrei Criteanul)"),
    PROHODUL("(Prohodul Domnului)"),
    SAMBATA_MARE("(Sambata Mare)"),
    POST("(post)");

    private String value;

    Post(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
