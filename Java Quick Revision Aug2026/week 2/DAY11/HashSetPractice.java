import java.util.*;
public class HashSetPractice{
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        //You can directly pass the ArrayList to the HashSet constructor:
        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);

        System.out.println(uniqueNumbers);
    }
}