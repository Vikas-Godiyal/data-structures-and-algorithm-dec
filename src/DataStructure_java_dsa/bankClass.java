package DataStructure_java_dsa;


abstract class bank
{
    double balance = 0;
    abstract void deposit(double amount);
    abstract void withdraw(double amount );
    void showBalance()
    {
        System.out.println("current balance is : "+ balance);

    }
}
 class SBI extends bank
{
    void deposit (double amount )
    {
        balance = balance + amount ;
        System.out.println("balance is : " + balance );
    }
    void withdraw(double amount ) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(" withdraw is " + balance);
        } else {
            System.out.println("you did not not have sufficient balance ");
        }
    }

}
public class bankClass {
    public static void main(String[] args) {
        bank bn = new SBI();
        bn.deposit(1000);
        bn.withdraw(500);
        bn.showBalance();
        System.out.println("----");

        bank bnn = new HDFC();
        bnn.deposit(2000);
        bnn.withdraw(100);
        bnn.showBalance();


    }
}

 class HDFC extends bank
{
    void deposit (double amount)
    {
     balance = balance + amount;
        System.out.println("balance is "+balance);
    }
    void withdraw(double amount)
    {
        if(amount<=balance) {
            balance = balance - amount;
            System.out.println("withdraw amount  is :" + amount);
        }
        else {
            System.out.println("you did not have sufficient balance ");

        }
    }

}
