package DAY7;
/*
Count(56780)    =5
     │
     │  1 + Count(5678)= 1+4
     ↓
Count(5678) =4
     │
     │  1 + Count(567)= 1+3
     ↓
Count(567) =3
     │
     │  1 + Count(56)= 1+2
     ↓
Count(56) =2
     │
     │  1 + Count(5)= 1+1 
     ↓
Count(5)  =1
     │
     │  1 + Count(0)= 1+0 
     ↓
Count(0)
     │
     └──→ return 0   ← BASE CONDITION
*/
public class RecursionCountDigits {
    static int Count(int n){
        if(n==0){
            return 0;
        }
        return 1+Count(n/10);
    }
    public static void main(String[] args) {
        int n=56780;
        System.out.println("count="+Count(n));
    }
}
