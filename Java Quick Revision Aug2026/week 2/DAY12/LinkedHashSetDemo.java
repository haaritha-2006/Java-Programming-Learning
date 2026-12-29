package DAY12;
/*
LinkedHashSet
→ duplicates not allowed
→ insertion order maintained 

|                 | HashSet            | LinkedHashSet   |
| --------------- |------------------- | --------------- |
| Duplicates      | ❌                | ❌             |
| Insertion order | ❌ Not guaranteed | ✅ Maintained  |
| `add()`         | ✅                | ✅             |
| `remove()`      | ✅                | ✅             |
| `contains()`    | ✅                | ✅             |
| `size()`        | ✅                | ✅             |
| `isEmpty()`     | ✅                | ✅             |
| `clear()`       | ✅                | ✅             |

*/
import java.util.LinkedHashSet;
public class LinkedHashSetDemo{
    public static void main(String[] args) {
        LinkedHashSet<String> skills=new LinkedHashSet<>();

        //add()
        skills.add("Java");
        skills.add("sql");
        skills.add("Python");
        skills.add("Python"); //removes duplicate

        //contains()
        System.out.println(skills.contains("Python"));

        //size()
        System.out.println(skills.size());

        //remove()
        System.out.println(skills.remove("Python")); 
        System.out.println(skills);

        //isEmpty()
        System.out.println(skills.isEmpty());

        //clear()
        skills.clear();


    }
}