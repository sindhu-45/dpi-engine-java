package com.dpi.inspection;

import org.pcap4j.packet.Packet;
import org.pcap4j.packet.TcpPacket;

public class TlsSniDetector {

    public static String detect(Packet packet) {

        TcpPacket tcp = packet.get(TcpPacket.class);
        if (tcp == null || tcp.getPayload() == null) return null;

        byte[] data = tcp.getPayload().getRawData();

        try {
            if (data.length < 5) return null;

            if (data[0] != 0x16) return null; // TLS handshake
            if (data[5] != 0x01) return null; // ClientHello

            int offset = 43;

            int sessionLen = data[offset] & 0xFF;
            offset += 1 + sessionLen;

            int cipherLen = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2 + cipherLen;

            int compLen = data[offset] & 0xFF;
            offset += 1 + compLen;

            int extLen = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
            offset += 2;

            int end = offset + extLen;

            while (offset + 4 < end) {
                int type = ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
                int len = ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
                offset += 4;

                if (type == 0x0000) { // SNI
                    int nameLen = ((data[offset + 3] & 0xFF) << 8) | (data[offset + 4] & 0xFF);
                    return new String(data, offset + 5, nameLen);
                }

                offset += len;
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }
}