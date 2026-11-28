// Abesh Aziz 252-35-188
package Assignment;
import java.util.Scanner;
abstract class MenuItem{
    private static int itemCount;
    private String name;
    private double basePrice;

    MenuItem(String name){
        this(name, 50);
    }

    MenuItem(String name, double basePrice){
        this.name= name;
        if(basePrice<0){
            System.out.println("Price cannot be negative. Keeping "+this.getBasePrice());
            return;
        }
        this.basePrice = basePrice;
        itemCount++;
    }

    public String getName(){
        return name;
    }

    public double getBasePrice(){
        return basePrice;
    }

    public void setBasePrice(double basePrice){
        if(basePrice<0){
            System.out.println("Price cannot be negative. Keeping "+this.basePrice);
        }
        this.basePrice = basePrice;
    }

    public static int getItemCount(){
        return itemCount;
    }

    public String toString(){
        return name+ " : "+calculatePrice()+ " Tk";
    }

    public abstract double calculatePrice();
}

class Food extends MenuItem{
    private boolean spicy;
    public Food(String name, double basePrice, boolean spicy){
        super(name, basePrice);
        this.spicy = spicy;
    }

    @Override public double calculatePrice(){
        if(spicy){
            return getBasePrice()+10;
        }
        else{
            return getBasePrice();
        }
    }

    @Override public String toString(){
        if(spicy){
            return super.toString()+ " (spicy)";
        }
        return super.toString();
        
    }
}

interface Discountable{
    public double applyDiscount(double percent);
}

class Beverage extends MenuItem implements Discountable{
    private int sizeMl;

    public Beverage(String name, double basePrice, int sizeMl){
        super(name, basePrice);
        this.sizeMl = sizeMl;
    }

    public double calculatePrice(){
        if(sizeMl>500){
            return getBasePrice()+15;
        }
        return getBasePrice();
    }

    public double applyDiscount(double percent){
        return calculatePrice()-calculatePrice()*(percent/100);
    }
}

class Order{
    private MenuItem[] items;
    private int count=0;


    public Order(int capacity){
        items = new MenuItem[capacity];
    }

    public void addItem(MenuItem item){
        if(count<items.length){
        items[count]=item;
        count++;
        }
        else{
            System.out.println("Order is full!");
        }
    }

    public void addItem(MenuItem item, int qty){
        for(int i=0; i<qty; i++){
            addItem(item);
        }
    }

    public double getTotal(){
        double total=0;
        for(int i=0; i<items.length; i++){
            total+=items[i].calculatePrice();
        }
        return total;
    }

    public void printReceipt(){
        for(int i=0; i<items.length; i++){
            System.out.println(i+". "+items[i].toString());
        }
    }
}

public class CampusCafe {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        String name = input.nextLine();
        System.out.println("Welcome, "+name.trim().toUpperCase()+"!");
        MenuItem i1 = new Food("Chicken Khichuri", 120, true);
        MenuItem i2 = new Food("Singara", 10, false);
        MenuItem i3 = new Beverage("Mango Juice", 60, 750);
        MenuItem i4 = new Beverage("Tea", -5, 150);
        Order o = new Order(5);
        o.addItem(i1);
        o.addItem(i2, 3);
        o.addItem(i3);
        o.addItem(i4);
        o.printReceipt();
        System.out.println("Total: "+o.getTotal()+" Tk");
        if(i3 instanceof Beverage) {
            Beverage mango = (Beverage) i3;
            System.out.println(mango.getName()+" after 10% off "+mango.applyDiscount(10));

        }
        System.out.println("Items created: "+MenuItem.getItemCount());
        input.close();
    }
}
