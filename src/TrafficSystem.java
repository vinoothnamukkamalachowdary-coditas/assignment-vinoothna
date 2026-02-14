/**8.Problem: Create a traffic control system where only 3 cars can pass through a tunnel at
 the same time. Use a semaphore to limit the number of cars that can be in the tunnel
 concurrently.
 Objective: Learn how to use Semaphore to control access to a limited number of
 resources in a multithreaded environment.**/

import java.util.concurrent.Semaphore;

class Tunnel {

    Semaphore semaphore = new Semaphore(3);

    public void pass() {

        try {
            semaphore.acquire();

            System.out.println(Thread.currentThread().getName() + " entered tunnel");

            Thread.sleep(1000);

            System.out.println(Thread.currentThread().getName() + " leaving tunnel");

            semaphore.release();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class TrafficSystem {

    public static void main(String[] args) {

        Tunnel tunnel = new Tunnel();

        Thread t1 = new Thread(() -> tunnel.pass(), "Car 1");
        Thread t2 = new Thread(() -> tunnel.pass(), "Car 2");
        Thread t3 = new Thread(() -> tunnel.pass(), "Car 3");
        Thread t4 = new Thread(() -> tunnel.pass(), "Car 4");
        Thread t5 = new Thread(() -> tunnel.pass(), "Car 5");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}