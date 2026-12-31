package org.calendar.ortodox.iulian.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Setter
@Getter
@ToString
public class ZiCalendar {
    private LocalDate veche;
    private LocalDate noua;
    private String ziSaptamana;
    private Sarbatoare sarbatoare;
    private String nume;
    private boolean duminica;
    private Post post;
}
