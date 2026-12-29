class MyThread1 extends Thread{
    public void run(){

// IMPLIES THE CURRENTLY RUNNING THREAD -t1 or t2

        Thread t = Thread.currentThread();

// GET NAME METHOD
        
        System.out.println("Running thread: "+ t.getName());
    }
}
public class currentThread {
    public static void main(String[] args) {
        
        System.out.println("Main thread: " + Thread.currentThread().getName());

        MyThread1 t1 = new MyThread1();
        MyThread1 t2 = new MyThread1();

        t1.start();
        t2.start();

    }
}
