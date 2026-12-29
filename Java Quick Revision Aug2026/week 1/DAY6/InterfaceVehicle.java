package DAY6;
interface Vehicle{
    public void ride();
}
class Bike implements Vehicle{
    public void ride(){
        System.out.println("He is riding bike");
    }
}
class Car implements Vehicle{
    public void ride(){
        System.out.println("he is riding a car");
    }
}
public class InterfaceVehicle {
    public static void main(String[] args) {
        Vehicle v;
        v=new Bike();
        v.ride();

        v=new Car();
        v.ride();
    }
}
