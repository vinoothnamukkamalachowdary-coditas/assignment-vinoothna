/**1.Problem: Create a program that simulates a race between 3 runners, each represented
by a separate thread. The threads should start at the same time and print their progress
in intervals. The race ends when the first runner completes a fixed number of steps.Objective:
 Understand how to start threads and manage their lifecycle using Thread
class or Runnable interface**/

import java.util.concurrent.atomic.AtomicBoolean;

class Runner extends Thread {

    private String runnerName;
    private static AtomicBoolean raceWon = new AtomicBoolean(false);   // To stop race when one wins
    private static final int FINISH_LINE = 10;
    private static int i;

    public Runner(String name) {
        this.runnerName = name;
    }

    @Override
    public void run() {
        for ( i = 1; i <= FINISH_LINE; i++) {

            // Stop if someone already won
            if (raceWon.get()) {
                break;
            }

            System.out.println(runnerName + " ran step " + i);


            // Critical Section
                if (i == FINISH_LINE && !raceWon.get()) {
                    raceWon.set(true);
                    System.out.println("🏆 " + runnerName + " wins the race!");
                }

            try {
                Thread.sleep(300);  // Simulate running time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }
}

public class RaceSimulation {

    public static void main(String[] args) {

        Runner r1 = new Runner("Runner 1");
        Runner r2 = new Runner("Runner 2");
        Runner r3 = new Runner("Runner 3");

        r1.start();
        r2.start();
        r3.start();
    }
}