package de.uniba.dsg.jaxrs.model.dto;

public class CrateDTO implements BeverageDTO {

    private int identifier;
    private BottleDTO bottle;
    private int noOfBottles;
    private double price;
    private int inStock;

    public CrateDTO() {

    }

    public int getId() {
        return identifier;
    }

    public void setId(int identifier) {
        this.identifier = identifier;
    }

    public BottleDTO getBottle() {
        return bottle;
    }

    public void setBottle(BottleDTO bottle) {
        this.bottle = bottle;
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
}
