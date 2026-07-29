package synchronization;

import java.util.concurrent.atomic.AtomicInteger;

public class App2 {
    private int  count  = 0;

    public static void main(String[] args) {
        App2 app = new App2();
        app.doWork();

    }

    private synchronized void increament(){
        count++;
    }

    private void doWork() {
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0 ; i < 10000; i ++ ) {
                    if ( i == 0 ) {
                        System.out.println("First : " + Thread.currentThread());
                    }
                    if ( i == 99999 ) {
                        System.out.println("Last : " + Thread.currentThread());
                    }
                    increament();

                }
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0 ; i < 10000; i ++ ) {
                    if ( i == 0 ) {
                        System.out.println("First : " + Thread.currentThread());
                    }
                    if ( i == 99999 ) {
                        System.out.println("Last : " + Thread.currentThread());
                    }
                    increament();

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


        System.out.println("Count is: " + count);
    }
}
