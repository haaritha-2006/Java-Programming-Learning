package ARRAYS;
import java.util.*;
public class ArraySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr3[]=new int[n];
        for(int i=0;i<n;i++){
            arr3[i]=sc.nextInt();
        }
        for (int var3 : arr3) {
            System.out.println(var3);
        }
        boolean found=false;
        int key=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr3[i]==key){
                found=true;
                    System.out.println("key found :"+key);
                    break;
            }
        }
        
        if(!found){
            System.out.println("element not found");
        }
        sc.close();
    }
}
