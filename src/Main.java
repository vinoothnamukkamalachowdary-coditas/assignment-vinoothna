/**2.Problem: Implement a counter that can be accessed by two threads: one thread
 increments the counter, and another thread reads its value.
 Objective: Demonstrate the effect of the volatile keyword in ensuring variable
 visibility between threads.**/

class Counter {
    volatile int count = 0;

    void printCount() {
        for (int i = 0; i < 5; i++) {
            System.out.println("The value read is: " + count);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    synchronized void increment() {
        count++;
        System.out.println("Incremented: " + count);
    }
}

class Main {
    public static void main(String[] args) {
        Counter c = new Counter();

        Thread t1 = new Thread(c::printCount);
        Thread t2 = new Thread(() -> {
            for(int i=0; i<3; i++) c.increment();
        });

        t1.start();
        t2.start();
    }
}
