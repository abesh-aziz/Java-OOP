package ExceptionHandling;
class IllegalAgeException extends Exception{
    IllegalAgeException(String message){
        super(message);
    }
}
public class Custom {
    static void check(int age) throws IllegalAgeException{
            if(age<18){
                throw new IllegalAgeException("Age: "+age+" is below 18");
            }
            System.out.println("Passed age verification");
        }
    public static void main(String[] args) {
        try{
            check(40);
            check(12);
        }
        catch(IllegalAgeException e){
            System.out.println(e.getMessage());
        }
        
    }
}
