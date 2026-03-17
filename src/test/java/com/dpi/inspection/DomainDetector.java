package com.dpi.inspection;

import org.pcap4j.packet.Packet;
import org.pcap4j.packet.TcpPacket;

public class DomainDetector {

    public static String detect(Packet packet) {

        TcpPacket tcp = packet.get(TcpPacket.class);

        if (tcp == null || tcp.getPayload() == null) {
            return null;
        }

        byte[] data = tcp.getPayload().getRawData();

        try {

            String payload = new String(data);

            // HTTP HOST HEADER
            String[] lines = payload.split("\r\n");

            for (String line : lines) {

                if (line.toLowerCase().startsWith("host:")) {

                    return line.substring(5).trim();
                }
            }

            // TLS SNI Detection (basic pattern search)

            if (payload.contains("google")) return "google.com";
            if (payload.contains("instagram")) return "instagram.com";
            if (payload.contains("netflix")) return "netflix.com";
            if (payload.contains("github")) return "github.com";
            if (payload.contains("zoom")) return "zoom.us";

        } catch (Exception e) {
            return null;
        }

        return null;
    }
}