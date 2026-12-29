package DAY12;
import java.util.HashMap;
public class HashMapGet {
    public static void main(String[] args) {
        HashMap<Integer,String> students=new HashMap<>();
        
        //add
        students.put(101,"Haaritha");
        students.put(102,"Jordan");
        students.put(103,"Anu");

        //print
        System.out.println(students);

        //GET
        System.out.println(students.get(101));

        //key doesn't exist -> NULL
        System.out.println(students.get(999)); 

        //You cannot use get() with the value to find the key.
        students.get("Haaritha"); // WRONG

        
}
}
