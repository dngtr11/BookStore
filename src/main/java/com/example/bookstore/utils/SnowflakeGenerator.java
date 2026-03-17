package com.example.bookstore.utils;

public class SnowflakeGenerator {
    private final long machineId;
    private final long epoch = 1700000000000L;

    private long sequence = 0L;
    private long lastTimestamp = -1L;

    public SnowflakeGenerator(long machineId) {
        this.machineId = machineId;
    }

    public synchronized long nextId() {

        long timestamp = System.currentTimeMillis();

        if (timestamp == lastTimestamp) {
            sequence = (sequence + 1) % 1000;
            if (sequence == 0) {
                while (timestamp <= lastTimestamp) {
                    timestamp = System.currentTimeMillis();
                }
            }
        } else {
            sequence = 0;
        }

        lastTimestamp = timestamp;

        long id = ((timestamp - epoch) * 1000)
                + (machineId * 100)
                + sequence;

        return id % 100000000000L; // giữ trong 11 số
    }
}
