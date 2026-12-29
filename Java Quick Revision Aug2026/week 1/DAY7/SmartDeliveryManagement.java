package DAY7;

abstract class Delivery{
    int deliveryid;
    String customername;
    double distance;
    
    double cost;
    static String companyname="QuickGo";
    static int numberOfdeliveries=0;

    abstract double calculateCost();
    public Delivery(int deliveryid,String customername,double distance){
        this.deliveryid=deliveryid;
        this.customername=customername;
        this.distance=distance;
        numberOfdeliveries++;
    }
    public int count(){
        return numberOfdeliveries;
    }
    void display(){
        System.out.println("DeliveryId:"+deliveryid);
        System.out.println("customer name:"+customername);
        System.out.println("distance:"+distance);
        System.out.println("company name:"+companyname);
        System.out.println(calculateCost());
    }

}
interface Trackability{
    public void track();
}
class BikeDelivery extends Delivery implements Trackability{
    public BikeDelivery(int deliveryid, String customername, double distance) {
        super(deliveryid, customername, distance);
    }
    double calculateCost(){
        cost=distance*10;
        System.out.println("Cost of Bike delivery is ");
        return cost;
    }
    public void track(){
        System.out.println("Bike is on the way");
    }
}
class CarDelivery extends Delivery implements Trackability{
    double parkingfee;
    public CarDelivery(int deliveryid, String customername, double distance,double parkingfee) {
        super(deliveryid, customername, distance);
        this.parkingfee=parkingfee;
    }
    double calculateCost(){
        cost=(distance*30)+parkingfee;
        System.out.println("Cost of Car delivery is ");
        return cost;
    }
    public void track(){
        System.out.println("Car is on the way");
    }
}
class ExpressDelivery extends Delivery implements Trackability{
    double expressfee;
    public ExpressDelivery(int deliveryid, String customername, double distance,double expressfee){
        super(deliveryid, customername, distance);
        this.expressfee=expressfee;
    }
    double calculateCost(){
        cost=(distance*20)+expressfee;
        System.out.println("Cost of Express delivery is ");
        return cost;
    }
    public void track(){
        System.out.println("Express is on the way");
    }
}

public class SmartDeliveryManagement{
    public static void main(String[] args) {
//ABSTRACT CLASS HAS DISPLAY()
        Delivery d;
        Trackability t;


//OBJECT CASTING TO CALL INTERFACE METHOD TRACK() WITHOUT
//CREATING ANOTHER OBJECT FOR INTERFACE

//1.Bike - d represents bike here and t casted to bike
        d=new BikeDelivery(1,"Haaritha",18);
        d.display();
        t = (Trackability) d;
        t.track();

//2.Car - d represents Car here and t casted to Car
        d=new CarDelivery(2,"Arun",45.28,20);
        d.display();
        t = (Trackability) d;
        t.track();

//3.Express - d represents Express here and t casted to Express
        d=new ExpressDelivery(3, "Ram", 70, 35.67);
        d.display();
        t = (Trackability) d;
        t.track();

//Total delivery count
        System.out.println("TOTAL DELIVERIES:"+d.count());
    }
}

