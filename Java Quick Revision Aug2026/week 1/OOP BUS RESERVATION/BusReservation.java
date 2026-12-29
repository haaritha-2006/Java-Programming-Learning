import java.util.*;

public class BusReservation {
    public static void main(String[] args) {

        ArrayList<Bus> buses=new ArrayList<Bus>(); //buses objects
        buses.add(new Bus(1,true,2));
        buses.add(new Bus(2,false,50));
        buses.add(new Bus(3,true,48));

        ArrayList<Booking>bookings=new ArrayList<Booking>();
        
        int useropt=1;
        Scanner sc=new Scanner(System.in);

        for(Bus b:buses){ //3 buses object 
            b.displayBusinfo();
        }
        while(useropt==1){
        System.out.println("enter 1 to book and 2 to exit");
        useropt=sc.nextInt();
        if(useropt==1){
            Booking booking=new Booking();
            if(booking.isAvailable(bookings,buses )){
                bookings.add(booking);
                System.out.println("booking is confirmed");
            }else{
                System.out.println("sorry bus is full try another date/bus");
            }
        }
    }
}
}