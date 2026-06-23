package Oopproject;

public class Main {
    public static void main(String[] args) {
        Bankaccount b = new Savingaccount("mohan", 1011, 10000);
        b.deposit(2000);
        b.withdraw(2000);
        b.withdraw(3000);
        b.showbalance();

    }
}
