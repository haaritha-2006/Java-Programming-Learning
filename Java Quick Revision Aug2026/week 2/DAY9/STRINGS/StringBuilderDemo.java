package STRINGS;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");

        //append
        sb.append("Backend");
        sb.append("developer fresher");

        //insert
        sb.insert(0,"Core ");

        //delete()-Removes characters from start to end - 1.
        sb.delete(26, 33);

        //reverse()
        sb.reverse();

        //stringbuilder tostring for viewing
        String res=sb.toString();
        System.out.println(res);
    }   
}
