/*
A Map stores data as:   Key → Value
Example:101 → Haaritha
Here:
               101 = key
        "Haaritha" = value
*/

/*
NOTE!!!!!
    "Just like HashSet, HashMap does not guarantee insertion order."
*/

/*
ONE IMPORTANT PUT() BEHAVIOR:

What happens if you do this?
                            students.put(101, "Haaritha");
                            students.put(101, "Priya");

    -----You don't get two 101s.
    -----The second put() updates/replaces the value
 */


package DAY12;

import java.util.HashMap;

public class HashMapPut {
    public static void main(String[] args) {
        HashMap<Integer,String> students=new HashMap<>();
        
        //add
        students.put(101,"Haaritha");
        students.put(102,"Jordan");
        students.put(103,"Anu");

        //print
        System.out.println(students);

//{101=Haaritha, 102=Jordan, 103=Anu}

        //HashMap keys are unique. so it update/replaces old value.

        students.put(104,"Arun");
        students.put(104,"Varun"); 

        //values can be duplicated.

        students.put(101,"Haaritha");
        students.put(102,"Haaritha");

        //print
        System.out.println(students); 
//{101=Haaritha, 102=Haaritha, 103=Anu, 104=Varun}

    }
}
