package com.join.join;

public class Order {
    private final int id;
    private final String item;
    private final int qty;

    public  Order(int id, String item, int qty){
        this.id = id;
        this.item = item;
        this.qty = qty;
    }
    public int getId(){return id;}
    public String getItem(){return item;}
    public int getQty(){return qty;}
}
