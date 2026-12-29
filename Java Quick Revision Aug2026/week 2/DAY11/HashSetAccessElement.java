import java.util.HashSet;
//Inside for(String x : skills), x represents the current element.
// compare x, not skills.
public class HashSetAccessElement {
    public static void main(String[] args) {
        HashSet<String>skills=new HashSet<>();
        skills.add("Java");
        skills.add("SQL");
        skills.add("Spring");

        for(String x:skills){
            if(x.equals("Java")){
            System.out.println(x);
        }
        }
    }
}
