package com.dpi.stats;
import com.dpi.model.AppType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import com.dpi.core.FlowTable;

public class StatsManager {

    private static AtomicInteger totalPackets = new AtomicInteger();
    private static AtomicInteger allowed = new AtomicInteger();
    private static AtomicInteger blocked = new AtomicInteger();

    private static ConcurrentHashMap<String, AtomicInteger> domainStats = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<AppType, AtomicInteger> appStats = new ConcurrentHashMap<>();
    // ✅ PACKET COUNT
    public static void incrementTotal() {
        totalPackets.incrementAndGet();
    }

    public static int getTotalPackets() {
        return totalPackets.get();
    }

    // ✅ ALLOWED / BLOCKED
    public static void incrementAllowed() {
        allowed.incrementAndGet();
    }

    public static void incrementBlocked() {
        blocked.incrementAndGet();
    }

    public static int getAllowedPackets() {
        return allowed.get();
    }

    public static int getBlockedPackets() {
        return blocked.get();
    }

    // ✅ DOMAIN STATS
    public static void recordDomain(String domain) {

        if (domain == null) return;

        // ❌ Skip local IPs
        if (domain.startsWith("192.") ||
                domain.startsWith("10.") ||
                domain.startsWith("172.")) {
            return;
        }

        domainStats
                .computeIfAbsent(domain, k -> new AtomicInteger())
                .incrementAndGet();
    }

    public static void printDomainStats() {
        System.out.println("\n===== DOMAIN STATS =====");

        domainStats.entrySet()
                .stream()
                .sorted((a, b) -> b.getValue().get() - a.getValue().get())
                .limit(10)
                .forEach(e -> System.out.println(e.getKey() + " → " + e.getValue()));
    }

    // ✅ APP STATS (basic placeholder)
    public static void printAppStats() {
        System.out.println("\n===== APP STATS =====");

        for (Map.Entry<AppType, AtomicInteger> entry : appStats.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }

    // ✅ FLOW COUNT
    public static int getTotalFlows() {
        return FlowTable.getFlowCount();
    }
    public static void recordApp(AppType app) {
        appStats.computeIfAbsent(app, k -> new AtomicInteger()).incrementAndGet();
    }
}