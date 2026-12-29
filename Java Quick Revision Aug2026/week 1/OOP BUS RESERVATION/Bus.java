public class Bus{
    private int busNo;
    private boolean Ac;
    private int capacity;

    Bus(int no,boolean ac,int cap){
        this.busNo=no;
        this.Ac=ac;
        this.capacity=cap;
    }

    public int getBusno(){
        return busNo;
    }
    public boolean getAc(){
        return Ac;
    }
    public void setAc(boolean ac){
        Ac=ac;
    }

    public int getCapacity(){//accessor method
        return capacity;
    }
    public void setCapacity(int cap){//mutator used to change value
        capacity=cap;
    }

    public void displayBusinfo(){
        System.out.println("bus no: "+busNo+"\nAc: "+Ac+"\ncapacity: "+capacity);
    }
}