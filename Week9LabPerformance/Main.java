package Week9LabPerformance;
//Abesh Aziz. 252-35-188
interface Discount{
    double apply(double bill);
    String label();
}

class StudentDiscount implements Discount{
    @Override public double apply(double bill){
        return bill*.1;
    }

    @Override public String label(){
        return "Student (10%)";
    }
}

class FacultyDiscount implements Discount{
    @Override public double apply(double bill){
        return bill*.15;
    }

    @Override public String label(){
        return "Faculty (15%)";
    }
}

class FestivalOffer implements Discount{
    @Override public double apply(double bill){
        if(bill>=300){
            return 50;
        }
        else{
            return 0;
        }
    }

    @Override public String label(){
        return "Festival (50 tk off on 300+)";
    }
}

public class Main {
    static void checkout(double bill, Discount d){
        System.out.println("Bill: "+bill+" | "+d.label()+" | "+ "Discount: "+d.apply(bill)+" tk"+" | Pay: "+(bill-d.apply(bill))+" tk");
    }
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Discount[] arr = {new StudentDiscount(),
            new FacultyDiscount(),
            new FestivalOffer(),
        };

        for(Discount d : arr){
            checkout(320, d);
        }
        checkout(200, new FestivalOffer());
    }
    
}
