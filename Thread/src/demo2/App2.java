package demo2;

class Runner2 implements  Runnable {

    @Override
    public void run() {
        for (int i = 0 ; i < 10 ; i ++ ){
            System.out.println(Thread.currentThread() );
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
public class App2 {
    public static void main(String[]arg) {
        Thread t1 = new Thread(new Runner2());
        Thread t2 = new Thread(new Runner2());
        t1.start();
        t2.start();
    }

}

