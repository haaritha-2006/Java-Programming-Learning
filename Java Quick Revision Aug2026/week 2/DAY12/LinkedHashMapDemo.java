package DAY12;

/*
| Map               | Main difference     |
| ----------------- | ------------------- |
|   HashMap         | No guaranteed order |
|   LinkedHashMap   |   Insertion order   |
|   TreeMap         |   Sorted by key     |

COMMON METHOD AS HASHMAP:
                        put()
                        get()
                        containsKey()
                        containsValue()
                        remove()
                        size()
                        isEmpty()
                        clear()
                        keySet()
                        values()
                        entrySet()
*/

import java.util.Map;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> std=new LinkedHashMap<>();

        //put
        std.put(1,"Haaritha");
        std.put(2,"Jasmine");
        std.put(3,"Dhruv");

        //get
        System.out.println(std.get(3));

        //print 
        System.out.println(std);

//LinkedHashMap maintains insertion order. === {1=Haaritha, 2=Jasmine, 3=Dhruv}

        //isEmpty()
        System.out.println(std.isEmpty());

        //containskey()
        System.out.println(std.containsKey(1));

        //containsValue()
        System.out.println(std.containsValue("Luha"));

        //remove
        System.out.println(std.remove(2));

        //keySet - get all keys
        System.out.println(std.keySet());

        //values() - get all values
        System.out.println(std.values());

        //entrySet
        System.out.println(std.entrySet());

        //for each + entry set
        for(Map.Entry<Integer,String> sdata:std.entrySet()){
            System.out.println(sdata.getKey()+"->"+sdata.getValue());
        }

        //clear()
        std.clear();

    }

    
}
