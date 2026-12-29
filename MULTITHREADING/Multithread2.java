//METHOD - 2   RUNNABLE INTERFACE

class Mytask implements Runnable{
    public void run(){
        System.out.println("Child thread using runnable");
    }
}
public class Multithread2 {
    public static void main(String[] args) {
        Mytask task=new Mytask();
        Thread t=new Thread(task);
        t.start();
        System.out.println("Main thread");
    }
}
