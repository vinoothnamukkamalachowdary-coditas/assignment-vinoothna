/**5.Problem: Create a program that processes a list of tasks (e.g., file downloads, image
 processing) using a thread pool. The program should dynamically allocate a fixed
 number of worker threads to complete the tasks.
 Objective: Implement a thread pool using ExecutorService and understand the
 benefits of reusing threads for multiple tasks.**/

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            int task = i;
            executor.execute(() -> {
                System.out.println("Task " + task + " executed by " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}