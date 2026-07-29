package synchronization;

import java.util.Scanner;

class Processor extends Thread {
    private volatile boolean stop = false;

    public void run() {

        while (!stop) {
            System.out.println("Hello");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }


    }

    public void shutdown() {
        stop = true;
    }

}


public class App {
    public static void main(String[] arg) {
        Processor proc1 = new Processor();
        proc1.start();
        System.out.println("Press return to sotp");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        proc1.shutdown();

    }
}
