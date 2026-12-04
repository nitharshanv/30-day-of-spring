package oopfundamentals;

public class BankApp {

    public static void main(String[] args){
        BankAccount acc1=new BankAccount("ac 010","arav",5000.0);
        BankAccount acc2=new BankAccount("ac 102","Priya",12400.0);
        //valid operations
        acc1.depositAmount(150);
        acc1.withDraw(200);

        //tesg guards
        acc1.depositAmount(-20);
        acc1.withDraw(-60);

        System.out.println(acc1.getOwnername() +"  ,  "+ acc1.getBalance());
        System.out.println(acc2.getOwnername() +"  ,  "+ acc2.getBalance());
    }
    }
