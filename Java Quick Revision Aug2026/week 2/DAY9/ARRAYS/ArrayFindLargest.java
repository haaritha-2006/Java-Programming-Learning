package ARRAYS;
import java.util.*;
public class ArrayFindLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr1=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }
        for(int var:arr1){
            System.out.println(var);
        }
        int largest=arr1[0];
        for(int i=0;i<n;i++){
                if(arr1[i]>largest){
                    largest=arr1[i];
                }
            }
                    System.out.println(largest);
                    sc.close();
        }

    }

