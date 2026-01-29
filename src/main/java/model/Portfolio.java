package model;

import java.util.ArrayList;

public class Portfolio<T> {
    private int nextId = 1;
    private int id ;
    private ArrayList<T> actifs = new ArrayList<>();
    private float investments;
    private int totalActivs;
    private Trader trader;

    public Portfolio(float investments, Trader trader) {
        this.id = nextId++;
        this.investments = investments;
        this.trader = trader;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public float getInvestments() {
        return investments;
    }

    public void setInvestments(float investments) {
        this.investments = investments;
    }

    public int getTotalActivs() {
        return totalActivs;
    }

    public void setTotalActivs(int totalActivs) {
        this.totalActivs = totalActivs;
    }

    public Trader getTrader() {
        return trader;
    }

    public void setTrader(Trader trader) {
        this.trader = trader;
    }

    public void addAsset(T a,float amount){
        if (investments < amount){

        }
        actifs.add(a);
        investments -= amount;
        totalActivs  = actifs.size();
    }

    public ArrayList<T> getActifs() {
        return actifs;
    }
}
