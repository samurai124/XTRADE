package model;


public class Trader extends Person{
    private static int nexId = 1;
    private int traderId;
    private float balance;
    private Portfolio portfolio;

    public Trader(String name, int age, float balance){
        super(name,age);
        this.traderId = nexId++;
        this.balance = balance;
    }

    public int getTraderId() {
        return traderId;
    }

    public void setTraderId(int traderId) {
        this.traderId = traderId;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    public void crediter(double montant){
        this.balance -= montant;
    }
    public void debiter(double montant){
        this.balance += montant;
    }
}
