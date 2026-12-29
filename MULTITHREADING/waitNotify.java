class Demo {

    synchronized void waiting() {
        try {
            System.out.println("Thread wait pannuthu");
            wait();
            System.out.println("Thread thirumba start aachu");
        } catch (Exception e) {
        }
    }

    synchronized void waking() {
        System.out.println("Thread wake pannuthu");
        notify();
    }
}

class MyThreadw extends Thread {
    Demo obj;

    MyThreadw(Demo obj) {
        this.obj = obj;
    }

    public void run() {
        obj.waiting();
    }
}

class MyThreadn extends Thread {
    Demo obj;

    MyThreadn(Demo obj) {
        this.obj = obj;
    }

    public void run() {
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        obj.waking();
    }
}

public class waitNotify {
    public static void main(String[] args) {

        Demo obj = new Demo();

        MyThreadw t1 = new MyThreadw(obj);
        MyThreadn t2 = new MyThreadn(obj);

        t1.start();
        t2.start();
    }
}
