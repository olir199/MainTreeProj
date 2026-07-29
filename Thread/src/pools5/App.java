package pools5;

import java.lang.reflect.Executable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Processor implements Runnable {
    private int id;

    public Processor(int id) {
        this.id = id;
    }
    public void run() {
        System.out.println("Starting: " + id );
        try {
              Thread.sleep(5000);
        } catch (InterruptedException e) {
              throw new RuntimeException(e);
        }
        System.out.println("Completed: " + id );
    }
}

public class App {
    public static void main ( String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        for(int i = 0 ; i < 5 ; i ++ ){
            executor.submit(new Processor(i));
        }
        executor.shutdown();
        System.out.println("All task submitted");

        try {
            executor.awaitTermination(1, TimeUnit.DAYS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("All task Completed");
    }


}
