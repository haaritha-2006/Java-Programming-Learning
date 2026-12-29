package DAY12;

/*
--------------------------------------------------------------------------------
| Method             | Meaning                                                 |
| ------------------ | ------------------------------------------------------- |
| `firstKey()`       | Smallest key                                            |
| `lastKey()`        | Largest key                                             |
| `higherKey(key)`   | Immediately greater key                                 |
| `lowerKey(key)`    | Immediately smaller key                                 |
| `ceilingKey(key)`  | Given key exists → same key; otherwise next greater key |
| `floorKey(key)`    | Given key exists → same key; otherwise next smaller key |
| `pollFirstEntry()` | Get + remove the entry with the smallest key            |
| `pollLastEntry()`  | Get + remove the entry with the largest key             |
--------------------------------------------------------------------------------
*/
import java.util.TreeMap;
public class TreeMapMethod {
    public static void main(String[] args) {
        TreeMap<Integer,String> tr=new TreeMap<>();

        //put
        tr.put(2,"67");
        tr.put(1,"89");
        tr.put(3,"28");

        //first()
        System.out.println(tr.firstKey());

        //last
        System.out.println(tr.lastKey());

        //higherKey
        System.out.println(tr.higherKey(2)); 

        //lowerKey
        System.out.println(tr.lowerKey(2)); 

        //ceilingKey
        System.out.println(tr.ceilingKey(2)); 
        System.out.println(tr.ceilingKey(3)); 

        //floorKey
        System.out.println(tr.floorKey(3));   
        System.out.println(tr.floorKey(4));

        //pollfirstentry
        System.out.println(tr.pollFirstEntry());
        System.out.println(tr);

        //polllastentry
        System.out.println(tr.pollLastEntry());
        System.out.println(tr);

    }
}
