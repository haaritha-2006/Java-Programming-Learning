package DAY13;
/*
Generics
│
├── Type safety ✅
├── <String>, <Integer> ✅
├── Why collections use wrapper classes ✅
├── Primitive vs wrapper ✅
├── Autoboxing ✅ int ->Integer
└── Unboxing ✅   Integer -> int
*/
/*
1.Generic Class <T> — 7 Short Notes
2.A generic class can work with different data types.
3.<T> is a type placeholder.
4.Syntax: class Box<T> { T value; }
5.T is replaced with an actual type when creating the object.
6.Box<String> → T becomes String.
7.Box<Integer> → T becomes Integer.
8.Generics provide type safety and code reusability.

class Box<T> {
    T value;
}
*/

import java.util.*;
class Box<T> {
    T value;
    void setValue(T value){
        this.value=value;
    }
}

public class GenericDemo {
    public static void main(String[] args) {

        Box<Integer> box = new Box<>();
        box.value = 100;
        System.out.println(box.value);
        Box<String> box1 = new Box<>();
        box1.value = "Hello";
        System.out.println(box1.value);

//method
        box.setValue(14);
        box1.setValue("Haaritha");
        System.out.println(box.value);
        System.out.println(box1.value);
        
    }
}



