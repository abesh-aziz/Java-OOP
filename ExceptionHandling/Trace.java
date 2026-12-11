package ExceptionHandling;

public class Trace {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        System.out.println(arr[1]);
        try{
            int x=5, y=0;
            System.out.println(arr[10]);
            System.out.println(x/y);//never catches because exception has already been thrown
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Wrong index");
        }
        catch(ArithmeticException e){
            System.out.println("Tried to divide by 0");
        }
        finally{
            System.out.println("Runs regardless");
        }
    }
}
