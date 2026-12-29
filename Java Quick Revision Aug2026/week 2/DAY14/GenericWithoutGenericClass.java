/*
GENERIC CLASS:
class Box<K,V>
→ K and V are declared at class level.
→ All methods inside the class can directly use K and V.

GENERIC METHOD:
<T> void show(T value)
→ T is declared at method level using <T>.
→ T can be used only within that method.

Key:
Class → class Box<K,V>
Method → <T> void show(T value)
*/

public class GenericWithoutGenericClass {
    public <T> void setValue(T value){
        System.out.println(value);
    }
    public static void main(String[] args) {
        GenericWithoutGenericClass a=new GenericWithoutGenericClass();
        a.setValue(10);
        a.setValue("Haaritha");
    }
}
