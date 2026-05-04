package ittimfn.sample;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        int taskCount = 50;
        ExecutorService exec = Executors.newFixedThreadPool(3);
        CountDownLatch latch = new CountDownLatch(taskCount);
        for (int i = 0; i < taskCount; i++) {
            exec.submit(new Task(i, latch));
        }

        exec.shutdown();
        try{
            // countDownLatchが0になるまで待機。
            // ExecutorServiceにtaskを登録すると、Threadがあくまで待機になるため、taskCountの初期値からスタート。
            // よほど早く終わっている場合は、若干減っている可能性がある。
            System.out.println("Wait Start. Count: " + latch.getCount());
            latch.await();
            if( !exec.awaitTermination(60, TimeUnit.SECONDS) ){
                exec.shutdownNow();
                if(!exec.awaitTermination(60, TimeUnit.SECONDS)){
                    System.err.println("cannot shutdown");
                }
            }
        } catch (InterruptedException e){
            exec.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
