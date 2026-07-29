package waitandnotify8;


import com.sun.jdi.InternalException;

import  java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;


public class App {
    private static BlockingQueue<Integer>  queue = new ArrayBlockingQueue<>(10);
    final Processor processor = new Processor();

    public static void main(String ars[]){
        App app =  new App();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    app.processor.produce();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    app.processor.consume();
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



}
