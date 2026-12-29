package DAY8;

public class ExceptionMultipleCatch {
    public static void main(String[] args) {
        int a1 = 20;
        int b1 = 0;
        int[] arr1 = {10, 20, 30};
        try {
        int c1=a1/b1;
        System.out.println(c1); //IT FACES ERROR
//so it STOP executing this try block from here
//thats why we didnt do to arr print stmt
        System.out.println(arr1[5]);
    }
    catch (ArithmeticException e) {
        System.out.println("Cannot divide by zero");
    }
    catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("Invalid array index");
    }
    }
}
