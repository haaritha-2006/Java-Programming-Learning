// METHODS = getName(), setName()

class MyThread3 extends Thread{
    public void run(){

// GETNAME         

        System.out.println("Running Thread:"+Thread.currentThread().getName());
    }
}
public class ThreadMethods {
    public static void main(String[] args) {
        System.out.println("Main thread:"+Thread.currentThread().getName());
        MyThread3 t1=new MyThread3();
        MyThread3 t2=new MyThread3();

// SET NAME 

        t1.setName("worker-1");
        t2.setName("worker-2");

        t1.start();
        t2.start();
    }
}
