import java.util.*;
class Students implements Comparable<Students>{
    int id;
    String name;
    Students(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int compareTo(Students other){
        return this.id-other.id;
    }
}
public class ComparableDemo {
    ArrayList<Students> std=new ArrayList<>();
    std.add(new Students(1,"Haarith"));
    std.add(new Students(3,"reah"));
    std.add(new Students(2,"amara"));
    Collections.sort(std);
    for(Students s:std){
        System.out.println(s.id+" "+s.name);
    }
    

}
