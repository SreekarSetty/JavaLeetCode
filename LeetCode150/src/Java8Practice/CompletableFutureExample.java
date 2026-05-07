package Java8Practice;

import java.util.concurrent.*;

public class CompletableFutureExample {

    public static void main(String[] args) throws Exception {

        CompletableFuture<Integer> future =
                CompletableFuture.supplyAsync(() -> {
                    return 10 + 20;
                });

        System.out.println("Doing other work...");

        Integer result = future.get();

        System.out.println(result);
        
    }
}
