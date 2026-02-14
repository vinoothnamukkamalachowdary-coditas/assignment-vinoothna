/**7.Problem: Write a program that simulates a resource that can be accessed by multiple
 threads, but only one thread at a time can modify it. Use ReentrantLock to ensure
 that each thread gets exclusive access to the resource.
 Objective: Explore the functionality of ReentrantLock compared to synchronized,
 including features like fairness and lock reentrancy.**/

import java.util.concurrent.locks.ReentrantLock;

class Resource {
    private ReentrantLock lock = new ReentrantLock();

    public void use() {
        lock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " using resource");
        } finally {
            lock.unlock();
        }
    }
}

public class LockExample {
    public static void main(String[] args) {
        Resource res = new Resource();

        Thread t1 = new Thread(res::use);
        Thread t2 = new Thread(res::use);

        t1.start();
        t2.start();
    }
}