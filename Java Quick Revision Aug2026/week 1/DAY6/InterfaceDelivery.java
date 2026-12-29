//A constructor must NOT have a return type.

interface DeliveryService{
    public double calculatecost();
}
class BikeDelivery implements DeliveryService{
    double rateperkm;
    double distance;
    double cost;
    public BikeDelivery(double rateperkm,double distance){
        this.rateperkm=rateperkm;
        this.distance=distance;
    }
    public double calculatecost(){
        cost=distance*rateperkm;
        System.out.println("bike:"); 
        return cost;
    }
}
class CarDelivery implements DeliveryService{
    double rateperkm;
    double distance;
    double parkingfee;
    double cost;
    public CarDelivery(double rateperkm,double distance,double parkingfee){
        this.rateperkm=rateperkm;
        this.distance=distance;
        this.parkingfee=parkingfee;
    }
    public double calculatecost(){
        cost=parkingfee+(distance*rateperkm);
        System.out.println("car:"); 
        return cost;
    }
}
class ExpressDelivery implements DeliveryService{
    double rateperkm;
    double distance;
    double cost;
    double expressfee;
    public ExpressDelivery(double rateperkm,double distance,double expressfee){
        this.rateperkm=rateperkm;
        this.distance=distance;
        this.expressfee=expressfee;
    }
    public double calculatecost(){
        cost=(distance*rateperkm)+expressfee;
        System.out.println("express:"); 
        return cost;
    }
}
public class InterfaceDelivery {
    public static void main(String[] args) {
        DeliveryService d;

        d=new BikeDelivery(10,23);
        System.out.println(d.calculatecost());


        d=new CarDelivery(15, 50, 40);
        System.out.println(d.calculatecost());

        d=new ExpressDelivery(70, 100, 50);
        System.out.println(d.calculatecost());

    }
}
