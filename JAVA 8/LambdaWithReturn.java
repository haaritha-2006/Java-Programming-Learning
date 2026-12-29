interface Calculator {
    int add(int a, int b);
}

public class LambdaWithReturn {
    public static void main(String[] args) {
        Calculator calc = (a, b) -> {
            return a + b;
        };

        System.out.println(calc.add(10, 20));
    }
}
