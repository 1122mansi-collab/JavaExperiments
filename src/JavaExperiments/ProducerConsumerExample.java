package JavaExperiments;

class SharedBuffer {

    int data;
    boolean available = false;

    // Producer puts data into the buffer
    synchronized void produce(int value) {

        try {
            while (available) {
                wait();
            }

            data = value;
            available = true;

            System.out.println("Produced: " + data);

            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    // Consumer takes data from the buffer
    synchronized void consume() {

        try {
            while (!available) {
                wait();
            }

            System.out.println("Consumed: " + data);

            available = false;

            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Producer extends Thread {

    SharedBuffer buffer;

    Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        buffer.produce(10);
        buffer.produce(20);
    }
}

class Consumer extends Thread {

    SharedBuffer buffer;

    Consumer(SharedBuffer buffer, String name) {
        super(name);
        this.buffer = buffer;
    }

    public void run() {
        System.out.println(getName() + " is waiting for data...");
        buffer.consume();
    }
}

public class ProducerConsumerExample {

    public static void main(String[] args) {

        SharedBuffer buffer = new SharedBuffer();

        Producer p = new Producer(buffer);

        Consumer c1 = new Consumer(buffer, "Consumer 1");
        Consumer c2 = new Consumer(buffer, "Consumer 2");

        c1.start();
        c2.start();
        p.start();

        try {
            p.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("All tasks completed.");
    }
}

