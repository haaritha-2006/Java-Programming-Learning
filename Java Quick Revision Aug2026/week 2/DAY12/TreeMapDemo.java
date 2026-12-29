package DAY12;

import java.util.TreeMap;
public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<Integer,String> tr=new TreeMap<>();

        //put
        tr.put(2,"Pacific Ocean");
        tr.put(1,"Indian Ocean");
        tr.put(3,"Atlantic Ocean");

        //print
        System.out.println(tr);

//Automatically SORT the order by KEY = {1=Indian Ocean, 2=Pacific Ocean, 3=Atlantic Ocean}
        
        //get
        System.out.println(tr.get(1));

        //same methods as hashmap,linkedhashmap

    }
    
}
