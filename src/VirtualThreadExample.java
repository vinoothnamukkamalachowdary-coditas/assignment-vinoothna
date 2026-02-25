import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
//Virtual Thread provide a lightweight,scalable and userfriendly concurrently managed by Java Runtime
public class VirtualThreadExample{
    public static void main(String[] args) throws InterruptedException {
        //Creation of Virtual Thread using ThreadBuilderAPI
        Thread t1 = Thread.ofVirtual().start(() -> {
            System.out.println("The thread is running");
        });
        t1.join();
        //Creation of Virtual Threads using ExecutorService
        try(var executor= Executors.newVirtualThreadPerTaskExecutor()){
            executor.submit(() -> {
                System.out.println("Thread started running");
            });
        }
    }
}