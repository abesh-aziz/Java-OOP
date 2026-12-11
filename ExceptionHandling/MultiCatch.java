package ExceptionHandling;

public class MultiCatch {
    public static void main(String[] args) {
      int[] arr = new int[5];
    String s ="abc"; //try 9 2 0

    try{ //risky code goes here
        int n = Integer.parseInt(s);
        arr[n] = 10/n;
        System.out.println("Stored: "+arr[n]);
    }
    catch(NumberFormatException e){
        System.out.println("Not a number");//written message
        System.out.println(e.toString());//exception+ java's message
        System.out.println(e.getMessage());//java's message
        System.out.println(e);//same as toString()
        e.printStackTrace();
        System.out.println(e.getClass().getSimpleName());//only exception name
    }
    catch(ArithmeticException e){
        System.out.println("Divided by 0");
    }
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Bad Index");
    }
    catch(Exception e){
        System.out.println("Other "+e);//must be last if specific possible exceptions are mentioned before
    }
    
    
}
}
