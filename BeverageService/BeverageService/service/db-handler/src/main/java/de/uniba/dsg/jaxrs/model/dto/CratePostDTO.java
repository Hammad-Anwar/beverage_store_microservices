package de.uniba.dsg.jaxrs.model.dto;

import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.model.error.ResponseException;
import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.core.Response;

public class CratePostDTO {

    private int bottleId;
    
    private int noOfBottles;

    private double price;
    
    private int inStock;

    public CratePostDTO() {
    }

    public int getBottleId() {
        return this.bottleId;
    }

    public void setBottle(int bottleId) {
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

    public Crate unmarshall() {
        Bottle bottle = (Bottle) BeverageService.getInstance().getBottleById(this.bottleId);
        
        if(bottle == null) {
            throw new ResponseException("Bottle doesn't exist", Response.Status.NOT_FOUND);
        }
        
        return new Crate(0, bottle, this.bottleId, this.noOfBottles, this.price, this.inStock);
    }

    @Override
    public String toString() {
        return "CratePostDTO{" +
                "bottle=" + bottleId +
                ", noOfBottles=" + noOfBottles +
                ", price=" + price +
                ", inStock=" + inStock +
                '}';
    }
}
