package DAY12;

import java.util.Map;
import java.util.HashMap;

public class HashmapPractice {
    public static void main(String[] args) {
        HashMap<Integer,Integer> students=new HashMap<>();
        //id,marks
        //add
        students.put(101,24);
        students.put(102,90);
        students.put(103,76);

        //print
        System.out.println(students);

        //get
        System.out.println(students.get(103));

        //containsKey(key)
        System.out.println(students.containsKey(105));

        //containsValue(value)
        System.out.println(students.containsValue(95));

        //remove
        System.out.println(students.remove(101));

        //print
        System.out.println(students);

        //for each
        for(Map.Entry<Integer,Integer> stdmark :students.entrySet()){
            System.out.println(stdmark.getKey()+"->"+stdmark.getValue());
        }
}
}
