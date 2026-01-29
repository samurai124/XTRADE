package model;

import java.util.ArrayList;
import java.util.Random;

abstract public class Asset {
    private static int nextId = 1;
    private int id;
    private String name;
    private float price ;
    private int quantity;
    private String type ;
    private ArrayList<Integer> intervale ;
    public Asset(String name, float price,ArrayList<Integer> intervale,int quantity,String type){
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.intervale = intervale;
        this.quantity = quantity;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    // function to update price randomly
    public void updateAssetPriceRandomly() {
        Random r = new Random();

        int minStep = intervale.getFirst();
        int maxStep = intervale.getLast();
        int change = r.nextInt(minStep, maxStep);

        float newPrice = this.price + change;

        if (newPrice > this.price) {
            System.out.println("📈 The price is up now: " + newPrice);
        } else if (newPrice < this.price) {
            System.out.println("📉 The price is down now: " + newPrice);
        } else {
            System.out.println("➖ No change: " + newPrice);
        }
        this.price = newPrice;
    }
}
