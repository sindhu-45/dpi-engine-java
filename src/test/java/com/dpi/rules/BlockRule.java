package com.dpi.rules;

public class BlockRule {

    private String domain;

    public BlockRule(String domain) {
        this.domain = domain;
    }

    public String getDomain() {
        return domain;
    }

    public boolean match(String detectedDomain) {

        if (detectedDomain == null) {
            return false;
        }

        return detectedDomain.contains(domain);
    }
}
