package com.dpi.inspection;

import com.dpi.model.AppType;

public class ApplicationDetector {

    public static AppType detect(int srcPort, int dstPort) {

        int port = dstPort;

        if (port == 80) return AppType.HTTP;
        if (port == 443) return AppType.HTTPS;
        if (port == 53) return AppType.DNS;

        return AppType.UNKNOWN;
    }
}