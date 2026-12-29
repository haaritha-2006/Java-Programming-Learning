package DAY12;

import java.util.TreeSet;

/*
COMMON TREE SET METHODS:
                            add()        
                            contains()   
                            remove()     
                            size()       
                            isEmpty()    
                            clear()     
                            
TREE - SPECIFIC METHODS:
                        --------------------------------------------------------
                        | Method        | Meaning                              |
                        | ------------- | ------------------------------------ |
                        | `first()`     | Smallest/first element               |
                        | `last()`      | Largest/last element                 |
                        | `higher(x)`   | Element immediately greater than `x` |
                        | `lower(x)`    | Element immediately smaller than `x` |
                        | `ceiling(x)`  | `x` or next greater element          |
                        | `floor(x)`    | `x` or next smaller element          |
                        | `pollFirst()` | Get + remove first                   |
                        | `pollLast()`  | Get + remove last                    |
                        --------------------------------------------------------
*/
public class TreeSetMethods {
    public static void main(String[] args) {
        TreeSet<Integer> num=new TreeSet<>();
        
        //add
        num.add(10);
        num.add(66);
        num.add(91);
        num.add(34);
        num.add(5);

        //print sorted order
        System.out.println(num);

//[5, 10, 34, 66, 91]

        //first
        System.out.println(num.first());

        //last
        System.out.println(num.last());

        //higher
        System.out.println(num.higher(34));

        //lower
        System.out.println(num.lower(5)); //null bcz no smaller value than 5

//[5, 10, 34, 66, 91]

        //ceiling()- Give me 34 itself if it exists, otherwise the next greater value.
        System.out.println(num.ceiling(34)); //34
        System.out.println(num.ceiling(50)); //66

        //floor()- Give me 34 itself if it exists, otherwise the next smaller value.
        System.out.println(num.floor(66));  //66
        System.out.println(num.floor(60));  //34 

        //poll first - It returns the smallest element AND removes it.
        System.out.println(num.pollFirst()); //removes 5

        //poll last - It returns the largest element AND removes it.
        System.out.println(num.pollLast()); //91

        //print remaining elements
        System.out.println(num);    //[10, 34, 66]


    }
    
}
