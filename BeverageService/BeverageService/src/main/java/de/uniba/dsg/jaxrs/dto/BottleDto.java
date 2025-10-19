package de.uniba.dsg.jaxrs.dto;

import jakarta.validation.constraints.*;
import jakarta.ws.rs.DefaultValue;

import java.io.Serializable;

public class BottleDto implements Serializable
{
    @NotNull(message = "ID must not be null")
    private int id;

    @NotNull(message = "Name must not be null")
    @NotBlank(message = "Name must not be blank")
    private String name;

    @Positive(message = "Price must be greater than zero")
    private double price;

    @PositiveOrZero(message = "Stock must be zero or greater")
    private int inStock;

    @PositiveOrZero(message = "Volume must be zero or greater")
    private double volume;

    @PositiveOrZero(message = "Volume Percent must be zero or greater")
    private double volumePercent;

    private boolean isAlcoholic;

    @NotNull(message = "Supplier must not be null")
    @NotBlank(message = "Supplier must not be blank")
    private String supplier;


    public BottleDto() {
    }

    public BottleDto(
            int id,
            String name,
            double price,
            int inStock,
            double volume,
            Boolean isAlcoholic,
            double volumePercent,
            String supplier
    ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inStock = inStock;
        this.volume = volume;
        this.isAlcoholic = isAlcoholic;
        this.volumePercent = volumePercent;
        this.supplier = supplier;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getters and setters


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }


    public Boolean getIsAlcoholic() {
        return isAlcoholic;
    }

    public void setIsAlcoholic(Boolean isAlcoholic) {
        this.isAlcoholic = isAlcoholic;
    }

    public double getVolumePercent() {
        return volumePercent;
    }

    public void setVolumePercent(Double volumePercent) {
        this.volumePercent = volumePercent;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }
}