package DAY3;
/*
final - class   - Cannot inherit
      - method  - Cannot override
      -variable - Cannot change the value
 */
public class finalvariable {

    public static void main(String[] args) {

        final int age = 20;
        //age = 25;  //uncomment this line shows error
        System.out.println(age);


    }
}
