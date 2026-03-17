package com.dpi.model;

import java.util.Objects;

public class FiveTuple {

    private final String srcIp;
    private final String dstIp;
    private final int srcPort;
    private final int dstPort;
    private final int protocol;

    public FiveTuple(String srcIp, String dstIp, int srcPort, int dstPort, int protocol) {
        this.srcIp = srcIp;
        this.dstIp = dstIp;
        this.srcPort = srcPort;
        this.dstPort = dstPort;
        this.protocol = protocol;
    }

    @Override
    public int hashCode() {
        return Objects.hash(srcIp, dstIp, srcPort, dstPort, protocol);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FiveTuple)) return false;
        FiveTuple f = (FiveTuple) o;
        return srcPort == f.srcPort &&
                dstPort == f.dstPort &&
                protocol == f.protocol &&
                srcIp.equals(f.srcIp) &&
                dstIp.equals(f.dstIp);
    }
}