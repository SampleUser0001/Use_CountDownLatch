package ittimfn.sample;

import java.util.concurrent.CountDownLatch;

public class Task implements Runnable {
    private final int id;
    private final CountDownLatch latch;

    public Task(int id, CountDownLatch latch) {
        this.id = id;
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            // Simulate work
            double randomValue = Math.random();
            long execTime = (long) (randomValue * 100);
            Thread.sleep(execTime);
            System.out.println("Task " + id + " completed. Exec time: " + execTime + "ms.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            latch.countDown();
        }
    }   
}
