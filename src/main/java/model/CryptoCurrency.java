package model;
import java.util.ArrayList;

public class CryptoCurrency extends Asset{

    public CryptoCurrency(String name, float price,ArrayList<Integer> intervale,int quantity,String type){
        super(name,price,intervale,quantity,type);
    }
}
