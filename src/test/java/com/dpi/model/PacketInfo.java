package com.dpi.model;

public class PacketInfo {

    private final String srcIp;
    private final String dstIp;
    private final int srcPort;
    private final int dstPort;

    private AppType application = AppType.UNKNOWN;
    private String domain = "UNKNOWN";

    public PacketInfo(String srcIp, String dstIp, int srcPort, int dstPort) {
        this.srcIp = srcIp;
        this.dstIp = dstIp;
        this.srcPort = srcPort;
        this.dstPort = dstPort;
    }

    // ✅ ADD THESE (MISSING METHODS)
    public String getSrcIp() { return srcIp; }
    public String getDstIp() { return dstIp; }
    public int getSrcPort() { return srcPort; }
    public int getDstPort() { return dstPort; }

    public void setApplication(AppType app) { this.application = app; }
    public AppType getApplication() { return application; }

    public void setDomain(String domain) { this.domain = domain; }
    public String getDomain() { return domain; }
}