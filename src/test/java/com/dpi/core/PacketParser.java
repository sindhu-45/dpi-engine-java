package com.dpi.core;

import com.dpi.model.PacketInfo;
import com.dpi.model.FiveTuple;

import org.pcap4j.packet.*;

public class PacketParser {

    public static PacketInfo parse(Packet packet) {

        IpV4Packet ip = packet.get(IpV4Packet.class);
        if (ip == null) return null;

        String srcIp = ip.getHeader().getSrcAddr().getHostAddress();
        String dstIp = ip.getHeader().getDstAddr().getHostAddress();

        int srcPort = 0;
        int dstPort = 0;
        int protocol = 0;

        TcpPacket tcp = packet.get(TcpPacket.class);
        UdpPacket udp = packet.get(UdpPacket.class);

        if (tcp != null) {
            srcPort = tcp.getHeader().getSrcPort().valueAsInt();
            dstPort = tcp.getHeader().getDstPort().valueAsInt();
            protocol = 6;
        } else if (udp != null) {
            srcPort = udp.getHeader().getSrcPort().valueAsInt();
            dstPort = udp.getHeader().getDstPort().valueAsInt();
            protocol = 17;
        } else {
            return null;
        }

        PacketInfo info = new PacketInfo(srcIp, dstIp, srcPort, dstPort);

        // 🔥 FLOW NORMALIZATION (A↔B same flow)
        String ip1 = srcIp.compareTo(dstIp) < 0 ? srcIp : dstIp;
        String ip2 = srcIp.compareTo(dstIp) < 0 ? dstIp : srcIp;

        int port1 = Math.min(srcPort, dstPort);
        int port2 = Math.max(srcPort, dstPort);

        FiveTuple flow = new FiveTuple(
                ip1,
                ip2,
                port1,
                port2,
                protocol   // ✅ FIXED
        );

        // ✅ OPTIONAL: only if PacketInfo has this method
        // info.setFlow(flow);

        return info;
    }
}