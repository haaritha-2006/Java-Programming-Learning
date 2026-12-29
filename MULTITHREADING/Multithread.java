//METHOD-1 EXTEND THREAD
class Mythread extends Thread{
    public void run(){
        System.out.println("Child Thread running");
    }
}
public class Multithread{
    public static void main(String[] args) {
        Mythread t=new Mythread();
        t.start();
        System.out.println("Main thread");
    }
}
//OUTPUT ORDER IS NOT FIXED = NON-DETERMINISTIC