package Java8Practice;


import java.util.concurrent.*;

public class FutureMultiExample {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(10);

        Callable<Integer> task = () -> {
            Thread.sleep(2000); // simulate heavy task
            return (int) (Math.random() * 100);
        };

        // Submit 20 tasks
        Future<Integer>[] futures = new Future[20];
        for (int i = 0; i < 20; i++) {
            futures[i] = executor.submit(task);
        }

        // Get results
        for (int i = 0; i < 20; i++) {
            System.out.println("Result of Task " + i + ": " + futures[i].get());
        }

        executor.shutdown();
    }
}