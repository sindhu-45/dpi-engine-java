package com.dpi.threading;

import org.pcap4j.packet.*;

import com.dpi.core.DPIEngine;
import com.dpi.core.FlowTable;
import com.dpi.model.*;
import com.dpi.core.PacketParser;
import com.dpi.rules.RuleManager;
import com.dpi.stats.StatsManager;

public class PacketWorker implements Runnable {

    private final Packet packet;

    public PacketWorker(Packet packet) {
        this.packet = packet;
    }

    @Override
    public void run() {

        try {
            // ✅ Count total packets
            StatsManager.incrementTotal();

            // ✅ Parse packet
            PacketInfo info = PacketParser.parse(packet);
            if (info == null) return;

            // ❌ Skip invalid ports
            if (info.getSrcPort() == 0 || info.getDstPort() == 0) {
                return;
            }

            // ✅ Extract protocol (TCP = 6, UDP = 17)
            int protocol = extractProtocol(packet);

            // ✅ Create flow key
            FiveTuple tuple = new FiveTuple(
                    info.getSrcIp(),
                    info.getDstIp(),
                    info.getSrcPort(),
                    info.getDstPort(),
                    protocol
            );

            // ✅ Get/Create flow
            Flow flow = FlowTable.getFlow(tuple);

            if (flow.isBlocked()) {
                StatsManager.incrementBlocked();
                return;
            }

            // ✅ Run DPI only for first few packets (optimization)
            if (flow.getPacketCount() <= 15) {
                DPIEngine.process(packet, info);
                StatsManager.recordApp(info.getApplication());

                // ✅ Save domain in flow if found
                if (flow.getDomain() == null &&
                        info.getDomain() != null &&
                        !info.getDomain().equals("UNKNOWN")) {

                    flow.setDomain(info.getDomain());
                }
            }

            // ======================================================
            // 🔥 DOMAIN RESOLUTION (FINAL FIX WITH FALLBACK)
            // ======================================================

            String domain = flow.getDomain();

            if (domain == null || domain.equals("UNKNOWN")) {

                String cached = com.dpi.cache.DnsCache.get(info.getDstIp());

                if (cached != null && !cached.equalsIgnoreCase("UNKNOWN")) {
                    domain = cached;

                } else {
                    try {
                        java.net.InetAddress addr = java.net.InetAddress.getByName(info.getDstIp());
                        String host = addr.getCanonicalHostName();

                        // ✅ Reverse DNS success
                        if (host != null && !host.equals(info.getDstIp())) {
                            domain = host.toLowerCase();
                        } else {
                            domain = info.getDstIp();
                        }

                    } catch (Exception e) {
                        domain = info.getDstIp();
                    }
                }
            }

            // ✅ Set resolved domain
            info.setDomain(domain);

            // ======================================================
            // ✅ Apply rules
            // ======================================================

            boolean blocked = RuleManager.isBlocked(domain);

            if (blocked) {
                flow.setBlocked(true);
                StatsManager.incrementBlocked();
            } else {
                StatsManager.incrementAllowed();
            }

            // ======================================================
            // ✅ Stats update
            // ======================================================

            StatsManager.recordDomain(domain);

        } catch (Exception e) {
            // Avoid crash due to malformed packets
        }
    }

    // 🔧 Extract protocol safely
    private int extractProtocol(Packet packet) {

        if (packet.contains(TcpPacket.class)) {
            return 6;
        } else if (packet.contains(UdpPacket.class)) {
            return 17;
        }

        return 0;
    }
}