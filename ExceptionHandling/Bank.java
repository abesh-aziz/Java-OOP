package ExceptionHandling;

class InsufficientFundsException extends Exception{//checked exception
    private double shortBy;
    InsufficientFundsException(double shortBy){
        super("Unable to withdraw. Short by: "+shortBy+" TK");
        this.shortBy = shortBy;
        }
    public double getShortBy(){
            return shortBy;
        }
}

class BankAcc{
    private double balance;
    BankAcc(double balance){
        this.balance=balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException{
        if(amount>balance){
            throw new InsufficientFundsException(amount-balance);
        }
        balance-=amount;
        System.out.println("Successfully withdrew: "+amount+" Tk");
    }
}
public class Bank {
    public static void main(String[] args) {
        BankAcc b = new BankAcc(5000);
        try{
            b.withdraw(3000);
            b.withdraw(3000);
        }
        catch(InsufficientFundsException e){
            System.out.println(e.getMessage());
            System.out.println(e.getShortBy());//behaves like a normal class object
        }
    }
}
