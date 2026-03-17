package com.dpi.report;

import com.dpi.stats.StatsManager;

public class ReportGenerator {

    public static void generate() {

        System.out.println("\n===============================");
        System.out.println("        TOP DOMAINS");
        System.out.println("===============================");
        StatsManager.printDomainStats();

        System.out.println("\n===============================");
        System.out.println("     TOP APPLICATIONS");
        System.out.println("===============================");
        StatsManager.printAppStats();

        System.out.println("\n===============================");
        System.out.println("        DPI FINAL REPORT");
        System.out.println("===============================");

        System.out.println("Total Packets : " + StatsManager.getTotalPackets());
        System.out.println("Allowed Packets : " + StatsManager.getAllowedPackets());
        System.out.println("Blocked Packets : " + StatsManager.getBlockedPackets());
        System.out.println("Total Flows : " + StatsManager.getTotalFlows());

        System.out.println("\nJSON report generated: dpi-report.json");
    }
}