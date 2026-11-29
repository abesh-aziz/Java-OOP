package Assignment;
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
        if(phone.length()==11 && phone.charAt(0)==0 && phone.charAt(1)==1){
            this.phone = phone;
        }
        else{
            this.phone = "00000000000";
            System.out.println("Invalid phone number: "+getPhone());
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
        System.out.println(note);
    }

    
}