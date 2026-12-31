package org.calendar.ortodox.iulian.model;

import java.util.HashMap;
import java.util.Map;

public class Luna {
    private final Map<Integer, String> luni;

    public Luna() {
        luni = new HashMap<>();
        luni.putAll(Map.of(
                1, "Ianuarie",
                2, "Februarie",
                3, "Martie",
                4, "Aprilie",
                5, "Mai",
                6, "Iunie",
                7, "Iulie",
                8, "August",
                9, "Septembrie",
                10, "Octombrie"
        ));
        luni.put(11, "Noiembrie");
        luni.put(12, "Decembrie");
    }

    public String getByKey(Integer key) {
        return luni.get(key);
    }

}
