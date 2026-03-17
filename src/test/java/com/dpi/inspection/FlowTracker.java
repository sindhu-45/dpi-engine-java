package com.dpi.inspection;

import java.util.HashMap;
import java.util.Map;

public class FlowTracker {

    private static Map<String, String> flowDomainMap = new HashMap<>();

    public static void storeDomain(String flowKey, String domain) {

        if (!domain.equals("UNKNOWN")) {
            flowDomainMap.put(flowKey, domain);
        }
    }

    public static String getDomain(String flowKey) {

        return flowDomainMap.getOrDefault(flowKey, "UNKNOWN");
    }
}
