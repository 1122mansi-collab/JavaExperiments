
package JavaExperiments;

class MyThread extends Thread {

    // Explicit default constructor
    MyThread() {
    }

    public void run() {

        System.out.println("Thread is running...");

        for (int i = 1; i <= 5; i++) {

            System.out.println("Count: " + i);

            Thread.yield();

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("Thread was interrupted!");
                return;
            }
        }

        System.out.println("Thread execution completed.");
    }
}

public class ThreadLifecycleControl {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        System.out.println("State before start: " + t1.getState());

        t1.start();

        System.out.println("State after start: " + t1.getState());

        try {

            Thread.sleep(500);

            t1.interrupt();

            t1.join();

        }
        catch (InterruptedException e) {
            System.out.println("Main thread interrupted!");
        }

        System.out.println("State after completion: " + t1.getState());
    }
}
