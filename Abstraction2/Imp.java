package Abstraction2;
interface Animal1{
    void eat();
}

interface Pet extends Animal1{
    void play();
    default void Is(){
        System.out.println("Is purring");
    }
}

class Cat implements Pet{
    @Override
    public void eat(){
        System.out.println("The cat eats bata fish");
    }

    @Override
    public void play(){
        System.out.println("It's scratching my sandal");
    }
}

public class Imp{
    public static void main(String[] args) {
        Pet c = new Cat();
        c.eat();
        c.play();
        c.Is();
        Cat cat = (Cat) c;
        cat.Is(); // downcasted objects still can use parent classes methdos
    }
}