package com.dpi.model;

public class Flow {

    private final FiveTuple tuple;

    private int packetCount = 0;
    private String domain;
    private boolean blocked = false;

    public Flow(FiveTuple tuple) {
        this.tuple = tuple;
    }

    // ✅ REQUIRED METHODS
    public void incrementPacketCount() {
        packetCount++;
    }

    public int getPacketCount() {
        return packetCount;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getDomain() {
        return domain;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public boolean isBlocked() {
        return blocked;
    }
}