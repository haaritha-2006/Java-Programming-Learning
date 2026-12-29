import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class Booking {
    String passengerName;
    int busNo;
    Date date;

    public Booking(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name of passenger");
        passengerName=sc.next();
        System.out.println("enter bus no:");
        busNo=sc.nextInt();
        System.out.println("enter date dd-mm-yyyy:");
        String dateinput=sc.next();

        SimpleDateFormat dateFormat=new SimpleDateFormat("dd-MM-yyyy");
        try{
            date=dateFormat.parse(dateinput);
        }catch(ParseException e){
            e.printStackTrace();
        }
    }
        public boolean isAvailable(ArrayList<Booking>bookings,ArrayList<Bus>buses){
            int capacity=0;
            for(Bus b:buses){
                if(b.getBusno()== busNo)
                    //Booking oda busNo
                {
                    capacity=b.getCapacity();
                }
            }
            int booked=0;
            for(Booking bo:bookings){//palaya booking bo.busNodate bo.
                if(bo.busNo==busNo && bo.date.equals(date)){ //date.busNo pudhu booking oda busNo
                    booked++;
                }
            }
            return booked<capacity?true:false;
        }
    }
