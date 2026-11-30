package Assignment;
import java.util.Scanner;
//Abesh Aziz. 252-35-188
abstract class WalletAccount{
    private String holderName;
    private String phone;
    protected double balance;
    private static int totalAccounts;

    WalletAccount(String holderName, String phone){
        this(holderName, phone, 0);
    }

    WalletAccount(String holderName, String phone, double openingBalance){
        this.holderName = holderName;
        if(openingBalance<0){
            this.balance = 0;
        }
        this.balance = openingBalance;
        setPhone(phone);
    }

    public void setPhone(String phone){
        if(phone.length()==11 && phone.startsWith("01")){
            this.phone = phone;
        }
        else{
            this.phone = "00000000000";
            System.out.println("Invalid phone number: "+phone);
        }
    }

    public String getName(){
        return holderName;
    }

    public String getPhone(){
        return phone;
    }

    public double getBalance(){
        return balance;
    }

    abstract public double transferee(double amount);
    abstract public String getType();

    void deposit(double amount){
        this.balance+=amount;
    }

    void deposit(double amount, String note){
        deposit(amount);
        System.out.println("Deposited "+amount+" Tk to "+getName()+" ("+ note+")");
    }

    void sendMoney(WalletAccount to, double amount){
        double fee = transferee(amount);
        double totalFee = amount+fee;
        if(getBalance()<totalFee){
            System.out.println("Transfer failed: not enough balance");
            return;
        }
        to.deposit(amount);
        this.balance-=totalFee;
        System.out.println(this.holderName+" sent "+amount+" Tk to "+to.getName()+ "(fee: "+fee+ "Tk)");
    }


    public String toString(){
        return "["+getType()+"]"+" Name | "+getName()+" Phone | "+getPhone()+" Balance "+getBalance()+" Tk";
    }
}

class PersonalAccount extends WalletAccount{

     PersonalAccount(String holderName, String phone){
        super(holderName, phone);
     }

     PersonalAccount(String holderName, String phone, double openingBalance){
        super(holderName, phone, openingBalance);
     }

    @Override 
    public String getType(){
        return "Personal";
    }

    @Override
    public double transferee(double amount){
        return amount*0.015;
    }
}

class MerchantAccount extends WalletAccount{

    MerchantAccount(String holderName, String phone){
        super(holderName, phone);
     }

     MerchantAccount(String holderName, String phone, double openingBalance){
        super(holderName, phone, openingBalance);
     }

     @Override 
    public String getType(){
        return "Merchant";
    }

    @Override
    public double transferee(double amount){
        return amount*0.01;
    }

    public String generateQR(){
        return "QR-"+getPhone().substring(7,11)+"-"+getName().toUpperCase().replace(" ",""); //substring() is end exclusive
    }
}

class AgentAccount extends WalletAccount{
    AgentAccount(String holderName, String phone){
        super(holderName, phone);
     }

     AgentAccount(String holderName, String phone, double openingBalance){
        super(holderName, phone, openingBalance);
     }

     @Override 
    public String getType(){
        return "Agent";
    }

    @Override
    public double transferee(double amount){
        return 0;
    }

    private double comission;
    public void cashIn(WalletAccount customer, double amount){
        comission = amount*0.005;
        if(getBalance()<amount){
            System.out.println("CashIn failed. Insufficient balance");
            return;
        }
        customer.deposit(amount);
        this.balance-=amount;
        System.out.println(getName()+ " cashed in " +amount+ " Tk for "+customer.getName()+" . Comission: "+comission+" Tk");
    }
}

public class TakaGo{
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Scanner input = new Scanner(System.in);
        int n;
        n = input.nextInt();
        input.nextLine();
        WalletAccount[] accounts = new WalletAccount[n];

        for(int i=0; i<accounts.length; i++){
            String type = input.nextLine();
            String name, phone;
            double amount;
            if(type.equals("P")){
                name = input.nextLine();
                phone = input.next();
                amount = input.nextDouble();
                input.nextLine();
                accounts[i]=new PersonalAccount(name, phone, amount);
            }
            else if(type.equals("M")){
                name = input.nextLine();
                phone = input.next();
                amount = input.nextDouble();
                input.nextLine();
                accounts[i]=new MerchantAccount(name, phone, amount);
            }
            else if(type.equals("A")){
                name = input.nextLine();
                phone = input.next();
                amount = input.nextDouble();
                input.nextLine();
                accounts[i]=new AgentAccount(name, phone, amount);
            }
            else{
                System.out.println("Invalid account creation type request");
            }
        }

        System.out.println("---- All Accounts ----");
        for(int i=0; i<accounts.length; i++){
            System.out.println(accounts[i].toString()+"| Fee on 1000 Tk: "+accounts[i].transferee(1000));
        }
        
        System.out.println("---- Transactions ----");
        accounts[0].sendMoney(accounts[1], 1000);
        accounts[0].sendMoney(accounts[1], 9000);
        accounts[1].deposit(250, "cash sale");

        for(int i=0; i<accounts.length; i++){
            if(accounts[i].getType().equals("Merchant")){
                MerchantAccount downcast = (MerchantAccount) accounts[i];
                System.out.println(downcast.generateQR());
            }
            if(accounts[i].getType().equals("Agent")){
                AgentAccount downcast = (AgentAccount) accounts[i];
                downcast.cashIn(accounts[0], 500);
            }
        }

        System.out.println("---- Summary ----");
        double total=0;
        for(int i=0; i<accounts.length; i++){
            System.out.println(accounts[i].toString());
            total+=accounts[i].getBalance();
        }
        System.out.println("Accounts: "+n+" | "+"Money in system: "+total+ " Tk");
        input.close();

    }
}