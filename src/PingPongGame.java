/**9.Problem: You are required to implement a Ping-Pong game using two threads. One
 thread should print "Ping" and the other should print "Pong" in a sequential and
 synchronized manner. Your program should ensure that "Ping" is printed, then "Pong",
 and so on, without any skipping or repeated prints.
 */
class PingPong {
    private boolean flag = true;

    public synchronized void ping() {
        while (!flag) {
            try { wait(); } catch (Exception e) {}
        }
        System.out.println("Ping");
        flag = false;
        notify();
    }

    public synchronized void pong() {
        while (flag) {
            try { wait(); } catch (Exception e) {}
        }
        System.out.println("Pong");
        flag = true;
        notify();
    }
}

public class PingPongGame {
    public static void main(String[] args) {
        PingPong game = new PingPong();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) game.ping();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) game.pong();
        });

        t1.start();
        t2.start();
    }
}