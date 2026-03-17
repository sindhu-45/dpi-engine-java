
package com.dpi.cache;

import java.util.concurrent.ConcurrentHashMap;

public class DnsCache {

    private static ConcurrentHashMap<String, String> ipToDomain = new ConcurrentHashMap<>();

    public static void put(String ip, String domain) {
        if (ip != null && domain != null) {
            ipToDomain.putIfAbsent(ip, domain); // 🔥 do not overwrite
        }
    }

    public static String get(String ip) {
        if (ip == null) return null;
        return ipToDomain.get(ip);
    }

    // Optional debug
    public static void debugPrint() {
        ipToDomain.forEach((ip, domain) ->
                System.out.println("CACHE: " + ip + " -> " + domain)
        );
    }
}