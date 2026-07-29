package producerconsumer7;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class App {
    private static BlockingQueue<Integer>  queue = new ArrayBlockingQueue<>(10);

    public static void main(String ars[]) {
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    producer();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    consumer();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    private static void  producer() throws InterruptedException {
        Random rnd = new Random();
        while(true) {
            queue.put(rnd.nextInt(100));
        }
    }

    private static void consumer() throws InterruptedException {
        Random random = new Random();
        while(true){
            Thread.sleep(100);
            if (random.nextInt(10) == 0 ) {
                Integer integer = queue.take();
                System.out.println("Taken value " + integer + " Queue size " + queue.size()) ;
            }
        }
    }

}
