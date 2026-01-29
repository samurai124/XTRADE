package model;

import java.util.ArrayList;

public class Stock extends Asset{

    private String company;
    public Stock(String name, float price, ArrayList<Integer> intervale,int quantity,String company,String type){
        super(name,price,intervale,quantity,type);
        this.company = company;
    }
    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
}
