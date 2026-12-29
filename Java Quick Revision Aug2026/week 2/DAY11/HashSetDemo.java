/*
A List allows duplicates: [Java, SQL, Java, Spring]

But a Set does not allow duplicate elements: [Java, SQL, Spring]

HashSet does not guarantee insertion order.

add()       → add element
contains()  → check element
remove()    → remove element
size()      → current count
isEmpty()   → empty check
clear()     → remove all


*/
import java.util.HashSet;
public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> skills=new HashSet<>();
        
        //add()
        skills.add("Java");
        skills.add("Html");
        skills.add("CSS");
        skills.add("PowerBI");
        skills.add("Excel");
        skills.add("Java");
        skills.add("Html");

        System.out.println(skills);
        
        //output:[Java, CSS, Excel, PowerBI, Html]
        
        //contains()
        System.out.println(skills.contains("Java"));

        //remove()
        skills.remove("PowerBI");

        //size()- duplicates ignored so unique values are counted
        System.out.println(skills.size());

        //isEmpty()
        System.out.println(skills.isEmpty());

        //for loop - Remember: HashSet has no get(index). so we cannot use get(i)
        for(String x : skills) {
            System.out.println(x);
        }

        //clear()
        skills.clear();

        //print
        System.out.println(skills);

        
    }
}
