package com.dpi.threading;

import org.pcap4j.packet.Packet;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class LoadBalancer {

    private ExecutorService executor;

    public LoadBalancer(int numThreads) {
        executor = Executors.newFixedThreadPool(numThreads);
    }

    public void submit(Packet packet) {
        executor.submit(new PacketWorker(packet));
    }

    public void shutdown() {
        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
