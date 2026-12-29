package STRINGS;
import java.util.*;
public class StringDemo {
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    String name=sc.nextLine();
//charAt
    System.out.println(name.charAt(0));
//length
    System.out.println(name.length());
//last character    
    System.out.println(name.charAt(name.length()-1));
//UpperCase
    System.out.println(name.toUpperCase());
//LowerCase
    System.out.println(name.toLowerCase());
//Contains
    System.out.println(name.contains("Java"));
//loop 
        for(int i=0;i<name.length();i++){
            System.out.println(name.charAt(i));
        }
//vowels+consonant
        int countv=0,countc=0;
        name=name.toLowerCase();
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            //Character.isLetter -avoid space only take character
            if(Character.isLetter(ch)){
                if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                countv++;
            }else{
                countc++;
            }
            }
            
           
        }
        System.out.println("vowel:"+countv+"\nconsonant:"+countc);
    }

    

}

