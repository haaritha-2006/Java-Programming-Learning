package DAY12;

import java.util.HashMap;
import java.util.Map;

public class HashMapMethods {
    public static void main(String[] args) {
        HashMap<Integer,String> students=new HashMap<>();
        
        //add
        students.put(101,"Haaritha");
        students.put(102,"Jordan");
        students.put(103,"Anu");

        //print
        System.out.println(students);

        //containsKey(key)
        System.out.println(students.containsKey(101));

        //containsValue(value)
        System.out.println(students.containsValue("Jordan"));

        //remove(key)
        //students.remove("Jordan");   // ❌
        System.out.println(students.remove(102));

        //size()
        System.out.println(students.size());

        //isEmpty()
        System.out.println(students.isEmpty());

        //keySet() - get all keys
        System.out.println(students.keySet()); 

        //values() - get all values
        System.out.println(students.values());

        //entrySet() - gets both key + value together
        System.out.println(students.entrySet());

        //we use entrySet() with a for-each loop:
/*Take one key-value pair at a time from students.entrySet() 
and put it inside en.
                
                students.entrySet()
                ┌─────────────────┐
                │ 101 = Haaritha  │ ← en
                │ 102 = Jordan    │
                │ 103 = Anu       │
                └─────────────────┘
*/
        for(Map.Entry<Integer,String> en:students.entrySet()){
            System.out.println(en.getKey()+" -> "+en.getValue());
        }
        //clear()
        students.clear();
    }
}
