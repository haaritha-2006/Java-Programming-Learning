package ARRAYS;
import java.util.*;
public class ArrayDemo{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        for (int var : arr) {
            System.out.print(var+" ");
        }
        System.out.println("\n"+arr[0]);
        System.out.println(arr[arr.length - 1]);  
        sc.close();
    }
}