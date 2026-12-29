package ARRAYS;
import java.util.*;
public class ArrayReverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr4[] =new int[n];
        for(int i=0;i<n;i++){
            arr4[i]=sc.nextInt();
        }
        for (int var4 : arr4) {
            System.out.print(var4);
        }
        for(int i=n-1;i>=0;i--){
            System.out.println( arr4[i]);
        }
    }
}
