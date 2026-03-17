package com.dpi.rules;

import java.util.HashSet;
import java.util.Set;

public class RuleManager {

    private static Set<String> rules = new HashSet<>();

    // Add rule
    public static void addRule(String rule) {
        if (rule != null && !rule.trim().isEmpty()) {
            rules.add(rule.trim().toLowerCase());
        }
    }

    // Check if domain should be blocked
    public static boolean isBlocked(String domain) {

        if (domain == null || domain.isEmpty()) {
            return false;
        }

        String d = domain.toLowerCase();

        for (String rule : rules) {

            if (d.contains(rule)) {
                return true;
            }
        }

        return false;
    }

    // Print loaded rules (debug purpose)
    public static void printRules() {
        System.out.println("Loaded Rules:");
        for (String r : rules) {
            System.out.println("- " + r);
        }
    }
}