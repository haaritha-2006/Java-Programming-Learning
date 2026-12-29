import java.lang.*;
import java.util.*;
//getId()          
//getName()                 setName()
//getPriority()             setPriority()
//isAlive()
class Cake2 extends Thread{
    public void run(){
        try{
            System.out.println("Mixing ingredients: "+Cake2.currentThread().getName());
            System.out.println("Baking: "+Cake2.currentThread().getName());
            System.out.println("Decorating: "+Cake2.currentThread().getName());
        
        }catch(Exception e){
            System.out.println("exception");
        }
        
    }
}
class ThreadFunctions{
    public static void main(String[] args) {
        int cakecount=4;
        for(int i=0;i<cakecount;i++){
            Cake2 c=new Cake2();
            c.start();
            c.setName("cake:"+(i+1));
            c.setPriority(Thread.MIN_PRIORITY);
            System.out.println(c.getPriority());
            System.out.println(c.isAlive());
            System.out.println(c.isDaemon());
            // try{
            //     if(i==1){
            //         c.sleep(2000);
            //     }
            // }catch(InterruptedException e){
            
            // }
        }
        
        System.out.println("outside for loop execute first before thread");
        // System.out.println(1/0);//error is shown at last and doesn't affect threads

    }
}