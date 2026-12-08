package org.example;

import java.util.ArrayList;
import java.util.List;

public class AuditLog {
    private static final List<String> ENTRIES = new ArrayList<>();

    public static void record(String operation) {
        // log.info(operation):
        if (ENTRIES.size() >= 1000) {
            ENTRIES.remove(0);
        }
        ENTRIES.add(operation);
    }
}
