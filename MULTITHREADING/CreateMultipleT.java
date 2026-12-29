class MyThread2 extends Thread {
    public void run() {
        System.out.println("Thread running");
    }
}
public class CreateMultipleT {
    public static void main(String[] args) {

        MyThread2 t1 = new MyThread2();
        MyThread2 t2 = new MyThread2();

        t1.start();
        t2.start();
    }
}

/*
main thread starts

t1.start() → new thread created

t2.start() → another new thread created

JVM scheduler runs them in any order

*/
