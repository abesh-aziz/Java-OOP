package Assignment;

abstract class MenuItem{
    private static int itemCount;
    private String name;
    private double basePrice;

    MenuItem(String name){
        this(name, 50);
    }

    MenuItem(String name, double basePrice){
        this.name= name;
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
            return;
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
public class CampusCafe {
    
}
