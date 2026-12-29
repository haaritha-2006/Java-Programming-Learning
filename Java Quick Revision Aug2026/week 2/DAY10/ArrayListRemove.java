package DAY10;

import java.util.*;
public class ArrayListRemove {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<String> str= new ArrayList<>();
        str.add("Java");
        str.add("Python");
        str.add("Spring");
        str.add("Hibernate");
        String key=sc.nextLine();
        boolean found=false;
        for(int i=0;i<str.size();i++){
            if(str.get(i).equals(key)){
                found=true;
                str.remove(key);
                System.out.println("book found and removed");
                break;
            }
        }
        if(!found){
            System.out.println("Book not found");
        }
    }
}
