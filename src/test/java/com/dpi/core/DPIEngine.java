package com.dpi.core;

import org.pcap4j.packet.Packet;

import com.dpi.inspection.*;
import com.dpi.model.*;

public class DPIEngine {

    public static void process(Packet packet, PacketInfo info) {

        // ✅ Detect application based on ports
        AppType app = ApplicationDetector.detect(info.getSrcPort(), info.getDstPort());
        info.setApplication(app);

        // 🔥 CRITICAL FIX: Always try DNS parsing (NO condition)
        // This ensures DNS packets are never missed
        DnsDetector.process(packet);

        String domain = null;

        // ✅ HTTP domain extraction
        if (app == AppType.HTTP) {
            domain = DomainDetector.detect(packet);
        }

        // ✅ HTTPS (TLS SNI) extraction
        else if (app == AppType.HTTPS) {
            domain = TlsSniDetector.detect(packet);
        }

        // ✅ Set domain if found
        if (domain != null && !domain.isEmpty()) {
            info.setDomain(domain);
        }
    }
}