package Abstraction2;
abstract class Animal{
    abstract public void eat();
    abstract public void move();
    public void life(){
        System.out.println("I breathe the same air as thy");
    }
}

class Human extends Animal{
    @Override
    public void eat(){
        System.out.println("The person is taking their meal");
    }

    @Override
    public void move(){
        System.out.println("The person is moving");
    }

    public void talk(){
        System.out.println("A person can talk");
    }
}

class Bird extends Animal{
    @Override 
    public void eat(){
        System.out.println("Bird is pecking on worms");
    }

    @Override public void move(){
        System.out.println("The bird is about to take off");
    }

    public void fly(){
        System.out.println("The bird can soar acros the sky");
    }
}

class Lion extends Animal{
    @Override
    public void eat(){
        System.out.println("The lion is feasting on it's meal");
    }

    @Override
    public void move(){
        System.out.println("The lion is on the move");
    }

    public void hunt(){
        System.out.println("The lion is stalking it's prey");
    }
}

public class TaskB {
    public static void main(String[] args) {
        Animal[] doubutsu = {new Human(), new Bird(), new Lion()};
        for(Animal a : doubutsu){
            a.life();
            a.eat();
            a.move();

            if(a instanceof Human){
                Human h = (Human) a;
                h.talk();
            }

            if(a instanceof Bird){
                Bird b = (Bird) a;
                b.fly();
            }

            if(a instanceof Lion){
                Lion l = (Lion) a;
                l.hunt();
            }
            System.out.println();
        }

    }
}
