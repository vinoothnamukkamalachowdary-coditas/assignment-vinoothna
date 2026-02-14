/**10.Problem : You are required to implement a Producer-Consumer system using two
 threads. The Producer thread should generate items (in this case, integers) and the
 Consumer thread should consume these items. The producer should wait if the buffer
 (queue) is full, and the consumer should wait if the buffer is empty.**/
import java.util.LinkedList;

public class ProducerConsumer {
    private static final int MAX_STEPS = 5; // Define the total number of steps

    public static void main(String[] args) throws InterruptedException {
        final PC pc = new PC();

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    pc.produce();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    pc.consume();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("Main threads finished execution.");
    }

    public static class PC {
        LinkedList<Integer> list = new LinkedList<>();
        int capacity = 2;
        private volatile int producedCount = 0;
        private volatile int consumedCount = 0;

        public void produce() throws InterruptedException {
            int value = 0;
            while (producedCount < MAX_STEPS) {
                synchronized (this) {
                    while (list.size() == capacity) {
                        System.out.println("List is full, producer is waiting...");
                        wait();
                    }
                    if (producedCount >= MAX_STEPS) break;

                    list.add(value);
                    System.out.println("Producer produced-" + value);
                    value++;
                    producedCount++;
                    notify();
                    Thread.sleep(1000);
                }
            }
        }

        public void consume() throws InterruptedException {
            while (consumedCount < MAX_STEPS) {
                synchronized (this) {
                    while (list.size() == 0) {
                        System.out.println("List is empty, consumer is waiting...");
                        wait();
                    }
                    if (consumedCount >= MAX_STEPS) break;

                    int val = list.removeFirst();
                    System.out.println("Consumer consumed-" + val);
                    consumedCount++;
                    notify();
                    Thread.sleep(1000);
                }
            }
        }
    }
}
