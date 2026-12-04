package oopfundamentals;
//encapsulation
public class BankAccount {


    public String accountNumber;
    private String ownername;
    private double balance;

    public  BankAccount (String accountNumber,String ownername,double initialBalance){
        this.accountNumber=accountNumber;
        this.ownername=ownername;
        this.balance=initialBalance;
    }

    public  void depositAmount(double amount){
        if (amount>0){
            this.balance+=amount;
            System.out.println("Deposited $"+amount+" into "+this.accountNumber);
        }
        else {
            System.out.println("invalid number");
        }
    }
    public  void withDraw(double amount){
        if (amount>0 && this.balance<amount){
            this.balance-=amount;
            System.out.println("withdrawn $"+amount+" into "+this.accountNumber);
        }
        else {
            System.out.println("invalid number");
        }
    }

    public String getOwnername() {
        return ownername;
    }

    public double getBalance() {
        return balance;
    }


}
