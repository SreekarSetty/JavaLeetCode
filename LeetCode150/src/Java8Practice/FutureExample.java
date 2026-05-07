package Java8Practice;
import java.util.concurrent.*;

public class FutureExample {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            Thread.sleep(2000);
            return 10 + 20;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Task submitted...");
        while(!future.isDone()) {
            System.out.println("Task still running...");
        }
        Integer result = future.get(); // blocks until result is ready
        

        System.out.println("Result: " + result);

        executor.shutdown();
    }
}