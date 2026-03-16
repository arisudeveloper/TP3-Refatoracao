package br.edu.infnet;

public class Item {
    private String product;
    private double price;
    private int quantity;

    public Item(String product, double price, int quantity) {
        this.product = product;
        this.price = price;
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return this.price * this.quantity;
    }

    public String getInfo() {
        return quantity + "x " + product + " - R$" + price;
    }
}