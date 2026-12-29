package DAY7;
public class RecursionString {
    static String reverse(String str){
        int len=str.length();
        if(len==0){
            return "";
        }
        return str.charAt(len-1)+reverse(str.substring(0, len - 1));
    }
public static void main(String[] args) {
    String str="JAVA";
    System.out.println("reversed str is "+  reverse(str));
}
}
