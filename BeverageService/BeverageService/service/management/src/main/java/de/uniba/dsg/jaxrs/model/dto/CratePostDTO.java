package de.uniba.dsg.jaxrs.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "cratePostDto")
@XmlType(propOrder = { "bottleId", "noOfBottles", "price", "inStock" })
public class CratePostDTO implements BeveragePostDTO {

    @XmlElement(required = true)
    @NotNull(message = "Bottle Id is required")
    
    private int bottleId;
    
    @Positive(message = "Number of bottles must be greater than 0")
    @XmlElement(required = true)
    private int noOfBottles;

    @Positive(message = "Price must be greater than 0")
    @XmlElement(required = true)
    private double price;
    
    @XmlElement(required = true)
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
