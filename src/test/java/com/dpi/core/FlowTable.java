package com.dpi.core;

import java.util.concurrent.ConcurrentHashMap;

import com.dpi.model.Flow;
import com.dpi.model.FiveTuple;

public class FlowTable {

    private static final ConcurrentHashMap<FiveTuple, Flow> flowMap = new ConcurrentHashMap<>();

    public static Flow getFlow(FiveTuple tuple) {
        return flowMap.computeIfAbsent(tuple, Flow::new);
    }
    public static int getFlowCount() {
        return flowMap.size();
    }
}