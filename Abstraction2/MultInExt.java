package Abstraction2;

interface printable{
    void print(String doc);
}

interface scannable{
    void scan(String doc);
}

interface officepc extends printable, scannable{
    default void copy(String doc){
        scan(doc);
        print(doc);
    }

}

class Office implements officepc{
    @Override
    public void print(String doc){
        System.out.println("Printing "+doc);
    }

    @Override 
    public void scan(String doc){
        System.out.println("Scanning "+doc);
    }
}
public class MultInExt {//Extending multiple interfaces
    public static void main(String[] args) {
        Office o = new Office();
        o.copy("Unemployment Reminder");
    }
}
