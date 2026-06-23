package Oopproject;

public class Savingaccount extends Bankaccount{
    private double minbalance = 1000;

    public Savingaccount( String accountname,int accountnum,double balance ){
        super( accountname,accountnum,balance);
    }
    void withdraw( double amount){
        if ( balance - amount >= minbalance){
            balance -=amount;
            System.out.println( amount + " amount withdraw succesfully" + " "+ "balanace remain :"+  balance);
        } else {
            System.out.println( " error : minimum" + minbalance + " balance needed");
        }
    }




}
