package STRINGS;
import java.util.*;
public class countString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();
        int countl=0,countd=0,counts=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            //Character.isLetterorDigit(ch) to check both
            if(Character.isLetter(ch)){
                countl++;
            }else if(Character.isDigit(ch)){
                countd++;
            }else{
                counts++;
            }
        }
        System.out.println("lettercount:"+countl+"\ndigitcount:"+countd+"\ncountspecial:"+counts);
    }
}
