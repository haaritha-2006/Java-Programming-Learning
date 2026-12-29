class MyThread4 extends Thread {
    public void run() {
        System.out.println(
            Thread.currentThread().getName() +
            " Priority: " +
            Thread.currentThread().getPriority()
        );
    }
}

public class priorityT {
    public static void main(String[] args) {

        MyThread4 t1 = new MyThread4();
        MyThread4 t2 = new MyThread4();

        t1.setName("Low");
        t2.setName("High");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}
