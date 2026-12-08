package Week8LabPerformance;
//252-35-188. Abesh Aziz
abstract class LibraryItem{
    protected String itemID;
    protected String title;
    protected int daysLate;

    LibraryItem(String itemId, String title, int daysLate){
        this.itemID = itemId;
        this.title = title;
        this.daysLate = daysLate;
    }

    abstract public double calculateFine();
    abstract public String itemType();

    public void printFineSlip(){
        System.out.println(itemID+" | "+title+" | "+itemType()+" | "+daysLate+" days late | "+"Fine: "+calculateFine()+ " Tk");
    }
}

class Book extends LibraryItem{
    Book(String itemId, String title, int daysLate){
        super(itemId, title, daysLate);
    }

    @Override 
    public double calculateFine(){
        if(daysLate>5){
            return 30;
        }
        return 5*daysLate;

    }

    @Override 
    public String itemType(){
        return "Book";
    }
}

class Magazine extends LibraryItem{
    Magazine(String itemId, String title, int daysLate){
        super(itemId, title, daysLate);
    }

    @Override 
    public double calculateFine(){
        if(daysLate>15){
            return 30;
        }
        return 2*daysLate;

    }

    @Override 
    public String itemType(){
        return "Magazine";
    }
}

class ThesisCopy extends LibraryItem{
    ThesisCopy(String itemId, String title, int daysLate){
        super(itemId, title, daysLate);
    }

    @Override 
    public double calculateFine(){
        if(daysLate>=0){
            return 100;
        }
        else{
            return 0;
        }

    }

    @Override 
    public String itemType(){
        return "Thesis";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        LibraryItem[] arr = {new Book("B-201", "Java: The Complete Reference", 4),
        new Magazine("M-305", "Tech Monthly", 20),
        new ThesisCopy("T-110", "Smart Campus Energy Study", 2)
            };

        double totalfine=0;
        for(LibraryItem l : arr){
            l.printFineSlip();
            totalfine+=l.calculateFine();
        }

        //LibraryItem x = new LibraryItem("X-1", "Test", 1);
        //Cannot instantiate the type LibraryItem
	
        System.out.println("Total fine: "+totalfine);
    }
}
