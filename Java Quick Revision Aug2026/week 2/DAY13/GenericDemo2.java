/*
class Student<K, V> {
    K id;
    V name;
}
*/
import java.util.*;
class Box<K,V>{
    K id;
    V name;
    void setValue(K id,V name){
        this.id=id;
        this.name=name;
    }
}
public class GenericDemo2 {
    public static void main(String[] args) {
        Box<Integer,String> b1=new Box<>();
        b1.id=1;
        b1.name="Abisha";
        System.out.println(b1.id);
        System.out.println(b1.name);

    //method
        b1.setValue(2, "Haaritha");
        System.out.println(b1.id +" "+ b1.name);
        
    }
}
