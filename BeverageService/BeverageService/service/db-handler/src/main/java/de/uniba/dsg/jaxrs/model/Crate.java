package de.uniba.dsg.jaxrs.model;

public class Crate implements Beverage{
    private int id;
    private Bottle bottle;
    private int bottleId;
    private int noOfBottles;
    private double price;
    private int inStock;

    public Crate() {}

    public Crate(int id, Bottle bottle, int bottleId, int noOfBottles, double price, int inStock) {
        this.id = id;
        this.bottle = bottle;
        this.noOfBottles = noOfBottles;
        this.price = price;
        this.inStock = inStock;
        this.bottleId = bottleId;
    }

    public int getId() {
        return id;
    }

    public void setId(final int id) {
        this.id = id;
    }
    
    public Bottle getBottle() {
        return bottle;
    }

    public void setBottle(Bottle bottle) {
        this.bottle = bottle;
    }

    public int getBottleId() {
        return this.bottleId;
    }

    public void setBottleId(int bottleId) {
        this.bottleId = bottleId;
    }

    public int getNoOfBottles() {
        return noOfBottles;
    }

    public void setNoOfBottles(int noOfBottles) {
        this.noOfBottles = noOfBottles;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getInStock() {
        return inStock;
    }

    public void setInStock(int inStock) {
        this.inStock = inStock;
    }

    @Override
    public String toString() {
        return "Crate{" +
                "identifier=" + id +
                ", bottle=" + bottle +
                ", noOfBottles=" + noOfBottles +
                ", price=" + price +
                ", inStock=" + inStock +
                '}';
    }
}
