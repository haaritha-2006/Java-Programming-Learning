import java.lang.*;
import java.util.*;

//parallel processing using thread class inherit-extends

class Cake extends Thread{
    public void run(){
        System.out.println("Mixing ingredients: "+Cake.currentThread().getId());
        System.out.println("Baking: "+Cake.currentThread().getId());
        System.out.println("Decorating: "+Cake.currentThread().getId());
        
    }
}
class CakeBakingMultiThreading{
    public static void main(String[] args) {
        int cakecount=4;
        for(int i=0;i<cakecount;i++){
            Cake c=new Cake();
            c.start();
        }
    }
}