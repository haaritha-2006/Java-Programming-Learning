package DAY6;
interface Notification{
    void send();
}
class SMS implements Notification{
    public void send(){
        System.out.println("send through sms");
    }
}
class Mail implements Notification{
    public void send(){
        System.out.println("send through mail");
    }
}
class Wsap implements Notification{
    public void send(){
        System.out.println("send through whatsapp");
    }
}
public class InterfaveNotification {
    public static void main(String[] args) {

        Notification n;
        
        n=new SMS();
        n.send();

        n=new Mail();
        n.send();

        n=new Wsap();
        n.send();
    }
}
