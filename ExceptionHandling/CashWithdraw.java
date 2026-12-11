package ExceptionHandling;

public class CashWithdraw {
    static void withdraw(int amount, int balance) throws Exception{//needed for checked exceptions
        if(amount>balance){
            throw new Exception("Not enough balance: "+balance);
        }
        System.out.println("Withdrawal succeeded");
    }
    public static void main(String[] args) {
        try{withdraw(1000, 500);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
}
}
