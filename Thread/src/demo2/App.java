package  demo2;
class Runner extends Thread {
    public Runner(String name)
    {
        super(name);
    }
    @Override
    public void run() {
        for (int i = 0 ; i < 10 ; i ++ ){
            System.out.println(this.getName() + " Hello " + i + Thread.currentThread());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

public class App {
    public static void main(String[] args) {
        Runner runner1 = new Runner("Runner1");
        runner1.start();

        Runner runner2 = new Runner("Runner2");
        runner2.start();

        // Main thread continues working here!
        for (int i = 0; i < 10; i++) {
            System.out.println("Main Thread: Hello " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Main thread finished!");
    }
}