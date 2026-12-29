package DAY12;

import java.util.TreeSet;

/*
TreeSet
→ unique
→ automatically sorted 

| Set             | Duplicate | Order               |
| --------------- | --------- | ------------------- |
| `HashSet`       | ❌         | No guaranteed order |
| `LinkedHashSet` | ❌         | Insertion order     |
| `TreeSet`       | ❌         | **Sorted order**    |

*/
public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> job=new TreeSet<>();
        
        //add
        job.add("Data Analyst");
        job.add("Software Developer");
        job.add("Java Developer"); //duplicates ignored
        job.add("Java Developer");

        System.out.println(job);
    }
}
