package Oopproject;

abstract class Bankaccount {
    private String accountname;
    private int accountnum;
    protected double balance;

    Bankaccount( String accountname,int accountnum,double balance){
        this.accountname = accountname;
        this.accountnum = accountnum;
        this.balance = balance;
    }
    String getAccountname(){
        return accountname;
    }
    int getAccountnum(){
        return accountnum;

    }
    double getBalance(){
        return balance;
    }
    void deposit( double amount){
        balance += amount;
        System.out.println(amount + " deposited succesfully"+ " " + balance);
    }
     abstract  void  withdraw( double amount);

    void showbalance(){
        System.out.println(accountname + " your balance is"+ "  " + balance);

    }

}
