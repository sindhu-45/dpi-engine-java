package com.dpi.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.pcap4j.core.Pcaps;
import org.pcap4j.core.PcapHandle;
import org.pcap4j.packet.Packet;

import com.dpi.threading.PacketWorker;

public class PcapReader {

    private static final int THREADS = 4;

    public void readFile(String file) {

        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        PcapHandle handle = null;

        try {

            handle = Pcaps.openOffline(file);

            Packet packet;

            while ((packet = handle.getNextPacket()) != null) {

                executor.submit(new PacketWorker(packet));
            }

        } catch (Exception e) {

            System.out.println("Error reading PCAP file");
            e.printStackTrace();

        } finally {

            if (handle != null) {
                handle.close();
            }
        }

        executor.shutdown();

        try {

            if (!executor.awaitTermination(10, TimeUnit.MINUTES)) {

                executor.shutdownNow();
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("\nPCAP Processing Completed.");
    }
}