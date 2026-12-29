import java.lang.*;
//runnable allows user use to inherit thread class along with other class too
//but extends only allows 1 class inherit nomultiple inheritance
 

class Cake implements Runnable{
    public void run(){
        System.out.println("Mixing ingredients: "+Thread.currentThread().getId());
        System.out.println("Baking: "+Thread.currentThread().getId());
        System.out.println("Decorating: "+Thread.currentThread().getId());
        
    }
}
public class CakeBakingRunnable {
    public static void main(String[] args) {
        int cakecount=4;
        for(int i=0;i<cakecount;i++){
            Cake c=new Cake();
            Thread t=new Thread(c);
            t.start();
        }
}
}
