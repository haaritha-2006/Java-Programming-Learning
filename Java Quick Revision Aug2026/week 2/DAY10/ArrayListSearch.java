package DAY10;

import java.util.*;
public class ArrayListSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> num=new ArrayList<>();
        num.add(10);
        num.add(44);
        num.add(182);
        num.add(60);
        num.add(75);
        int key=sc.nextInt();
        boolean found=false;
        for(int i=0;i<num.size();i++){
            if(num.get(i)==key){
                found=true;
                System.out.println("key found");
                break;
            }
        }
        if(!found){
            System.out.println("key not found");
        }
    }
}
