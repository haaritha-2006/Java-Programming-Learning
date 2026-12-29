package DAY8;

public class ExceptionArray {
    public static void main(String[] args) {
        int arr[]={40,50,60};
        try{
            System.out.println(arr[5]);
            
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }
        System.out.println("program finshed");
    }
}
