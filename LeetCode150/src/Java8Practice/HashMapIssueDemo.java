package Java8Practice;

import java.util.HashMap;
import java.util.Map;

public class HashMapIssueDemo {

	static Map<String, Integer> map = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

    	Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                map.put("key", i);   // Multiple threads writing same key
            }
        };


        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Value: " + map.get("key"));
    }
}
