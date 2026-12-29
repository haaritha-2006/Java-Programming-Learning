package DAY8;

/*
throw = DO it
throws = DECLARE it
*/
public class throwsDemo {
    static void checkAge(int age) throws Exception {
    if (age < 18) {
        throw new Exception("Not eligible");
    }
    }
    public static void main(String[] args) {
    try {
        checkAge(17);
    }
    catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}
