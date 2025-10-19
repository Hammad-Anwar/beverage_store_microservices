package de.uniba.dsg.jaxrs.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class CrateDto {

    private Integer id; // Crate ID

    @NotNull(message = "bottleId must not be null")
    private int bottleId; // Bottle ID

    @Min(value = 2, message = "Bottles must be greater or equal to 2")
    private int noOfBottles;

    @Positive(message = "Price must be greater than zero")
    private double price;

    @PositiveOrZero(message = "Stock must be zero or greater")
    private int inStock;

    private BottleDto bottle;



    // Getters and setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBottleId() {
        return bottleId;
    }

    public void setBottleId(Integer bottleId) {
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



    public BottleDto getBottle() {
        return bottle;
    }

    public void setBottle(BottleDto bottle) {
        this.bottle = bottle;
    }
}