package Abstraction2;
abstract class Vehicle{
    public Vehicle(){
        System.out.println("Vehicle Created");
    }

    abstract public void move();
    public void carry(){
        System.out.println("Carrying Hostages");
    }
}

class Car extends Vehicle{
    public void move(){
        System.out.println("Car is drifting");
    }
}

class Boat extends Vehicle{
    public void move(){
        System.out.println("Boat is sailing");
    }
}

public class TaskA {
    public static void main(String[] args) {
        Vehicle types[] = {new Car(), new Boat()};
    

    for(Vehicle v : types){
        v.move();
        v.carry();
    }
}
}