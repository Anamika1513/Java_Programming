// Creating a thread by extending the Thread class
class MyThread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread is running: " + i);

            try {
                Thread.sleep(500);  // pause for 0.5 sec
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {

        MyThread t = new MyThread();  // Creating thread object
        t.start();                    // Starting the thread

        System.out.println("Main method ends...");
    }
}
