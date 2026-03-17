package com.dpi;

import com.dpi.cache.DnsCache;
import com.dpi.core.PcapReader;
import com.dpi.report.ReportGenerator;
import com.dpi.rules.RuleLoader;
import com.dpi.stats.StatsManager;

public class Main {

    public static void main(String[] args) {
        System.setProperty("org.slf4j.simpleLogger.defaultLogLevel", "error");
        System.out.println("=================================");
        System.out.println("      DPI ENGINE STARTED");
        System.out.println("=================================");

        String input = "output.pcap";

        RuleLoader.loadRules("rules.txt");

        PcapReader reader = new PcapReader();
        reader.readFile(input);

       // StatsManager.printDomainStats();

        ReportGenerator.generate();
      //  DnsCache.debugPrint();
        com.dpi.cache.DnsCache.debugPrint();
    }
}
