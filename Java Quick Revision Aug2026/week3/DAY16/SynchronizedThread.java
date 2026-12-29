import java.lang.*;
class CakeCounter{
    int count=0;
    public synchronized void increament(){
    count++;
}
}
class Team implements Runnable{
    CakeCounter counter;
    Team(CakeCounter counter){
        this.counter=counter;
    }
    public void run(){
        for(int i=0;i<1000;i++){
            counter.increament();
        }
    }
}
public class SynchronizedThread {
    public static void main(String[] args) {
        CakeCounter counter=new CakeCounter();
        
        Thread team1=new Thread(new Team(counter));
        Thread team2=new Thread(new Team(counter));
        team1.start();
        team2.start();
        try{
            team1.join();
            team2.join();
        }catch(Exception e){

        }
        System.out.println(counter.count);
    }
}
