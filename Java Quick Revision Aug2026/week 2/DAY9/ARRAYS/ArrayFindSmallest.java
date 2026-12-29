package ARRAYS;
import java.util.*;
public class ArrayFindSmallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr2[]=new int[n];
        for(int i=0;i<n;i++){
            arr2[i]=sc.nextInt();
        }
        for (int var2 : arr2) {
            System.out.println(var2);
        }
        int smallest=arr2[0];
        for(int i=0;i<n;i++){
            if(arr2[i]<smallest){
                smallest=arr2[i];
            }
        }
        System.out.println(smallest);
        sc.close();
    }
}
