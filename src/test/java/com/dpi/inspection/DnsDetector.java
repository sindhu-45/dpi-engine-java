package com.dpi.inspection;

import org.pcap4j.packet.*;
import org.pcap4j.packet.namednumber.DnsResourceRecordType;

import com.dpi.cache.DnsCache;

public class DnsDetector {

    public static void process(Packet packet) {

        DnsPacket dns = packet.get(DnsPacket.class);
        if (dns == null) return;

       // System.out.println("DNS PACKET FOUND");

        try {
            // ✅ Only DNS responses
            if (!dns.getHeader().isResponse()) return;

            for (DnsResourceRecord ans : dns.getHeader().getAnswers()) {

                String domain = ans.getName().getName()
                        .replaceAll("\\.$", "")
                        .toLowerCase();

                // ✅ A record (IPv4)
                if (ans.getDataType() == DnsResourceRecordType.A) {

                    DnsRDataA data = (DnsRDataA) ans.getRData();
                    String ip = data.getAddress().getHostAddress();

                    DnsCache.put(ip, domain);

                    System.out.println("DNS MAP: " + domain + " -> " + ip);
                }

                // ✅ AAAA record (IPv6)
                else if (ans.getDataType() == DnsResourceRecordType.AAAA) {

                    DnsRDataAaaa data = (DnsRDataAaaa) ans.getRData();
                    String ip = data.getAddress().getHostAddress();

                    DnsCache.put(ip, domain);

                    System.out.println("DNS MAP (IPv6): " + domain + " -> " + ip);
                }

                // ✅ CNAME handling
                else if (ans.getDataType() == DnsResourceRecordType.CNAME) {

                    DnsRDataCName cname = (DnsRDataCName) ans.getRData();
                    String alias = cname.getCName().getName()
                            .replaceAll("\\.$", "")
                            .toLowerCase();

                    DnsCache.put(alias, domain);

                    System.out.println("CNAME MAP: " + alias + " -> " + domain);
                }
            }

        } catch (Exception e) {
            System.out.println("DNS parsing error: " + e.getMessage());
        }
    }
}