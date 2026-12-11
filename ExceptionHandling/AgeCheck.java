package ExceptionHandling;

public class AgeCheck {
    static void agecheck(int age){
        if(age<18){
            throw new IllegalArgumentException("Under 18: "+age);//unchecked exception
        }
        System.out.println("Access granted");
    }

    public static void main(String[] args) {
        try{
            agecheck(40);
            agecheck(12);
        }
        catch(IllegalArgumentException e){
            System.out.println("Denied: "+e.getMessage());
            //System.out.println(e);
        }
    }
}
