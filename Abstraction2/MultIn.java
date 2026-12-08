package Abstraction2;

interface flyable{
    void fly();
}

interface swimmable{
    void swim();
}

class RubberDucky implements flyable, swimmable{
    @Override 
    public void fly(){
        System.out.println("Rubber ducky is levitating!");
    }
    
    @Override 
    public void swim(){
        System.out.println("Rubber ducky is floating");
    }
}
public class MultIn {//implementing multiple interfaces
    public static void main(String[] args) {
        RubberDucky duck = new RubberDucky();
        duck.fly();
        duck.swim();

        flyable up = duck; //implicit upcasting
        up.fly(); //runs child classes overriden version
        //up.swim(); error 
    }
}
