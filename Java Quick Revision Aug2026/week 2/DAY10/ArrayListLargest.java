package DAY10;
import java.util.ArrayList;
//can use Collections.max()

public class ArrayListLargest {
    public static void main(String[] args) {
        ArrayList<Integer> num=new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(99);
        num.add(45);
        int largest=num.get(0);
        for(int i=0;i<num.size();i++){
            if(num.get(i)>largest){
                largest=num.get(i);
            }
        }
        System.out.println(largest);
    }
}
