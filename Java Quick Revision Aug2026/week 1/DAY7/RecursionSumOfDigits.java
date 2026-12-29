package DAY7;

public class RecursionSumOfDigits {
    static int SumOfd(int n){
        if(n==0){
            return 0;
        }
        return (n%10)+SumOfd(n/10);
    }
    public static void main(String[] args) {
        int n=33;
        System.out.println(SumOfd(n));
    }
}
