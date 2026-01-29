package model;

public class Transaction {
    private static int nextId = 1;
    private int id ;
    private Asset actif;
    private Trader trader;
    private float priceAtExecution;
    private String typeOperation;
    private int quantite;

    public Transaction(Asset actif,Trader trader,float priceAtExecution,String typeOperation,int quantite){
        this.id = nextId++;
        this.actif = actif;
        this.trader = trader;
        this.priceAtExecution = priceAtExecution;
        this.typeOperation = typeOperation;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Asset getActif() {
        return actif;
    }

    public void setActif(Asset actif) {
        this.actif = actif;
    }

    public Trader getTrader() {
        return trader;
    }

    public void setTrader(Trader trader) {
        this.trader = trader;
    }

    public float getPriceAtExecution() {
        return priceAtExecution;
    }

    public void setPriceAtExecution(float priceAtExecution) {
        this.priceAtExecution = priceAtExecution;
    }

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
