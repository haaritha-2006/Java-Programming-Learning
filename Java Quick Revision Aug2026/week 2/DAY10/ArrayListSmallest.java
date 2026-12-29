package DAY10;
import java.util.ArrayList;

// can also use Collections.min()

public class ArrayListSmallest {
    public static void main(String[] args) {
        ArrayList<Integer>num=new ArrayList<>();
        num.add(45);
        num.add(12);
        num.add(89);
        num.add(7);
        num.add(34);
        int small=num.get(0);
        for(int i=0;i<num.size();i++){
            if(num.get(i)<small){
                small=num.get(i);
            }
        }
        System.out.println(small);

    }
}
