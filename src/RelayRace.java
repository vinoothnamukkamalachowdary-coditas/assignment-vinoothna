/**6.Problem: Simulate a relay race where each runner (thread) has to wait for the previous
 runner to finish before starting. Use CountDownLatch to ensure that the second runner
 starts only after the first runner finishes, and so on.
 Objective: Learn how to use CountDownLatch to coordinate between threads where
 some threads need to wait for others to finish.**/

import java.util.concurrent.CountDownLatch;

public class RelayRace {

    public static void main(String[] args) throws Exception {

        CountDownLatch latch = new CountDownLatch(1);

        Thread runner1 = new Thread(() -> {
            System.out.println("Runner 1 finished");
            latch.countDown();
        });

        Thread runner2 = new Thread(() -> {
            try {
                latch.await();
                System.out.println("Runner 2 started");
            } catch (Exception e) {}
        });

        runner1.start();
        runner2.start();
    }
}