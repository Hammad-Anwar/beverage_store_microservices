package de.uniba.dsg.jaxrs.model.dto;

public class BottleDTO implements BeverageDTO{
    private int id;
    private String name;
    private double volume;
    private boolean isAlcoholic;
    private double volumePercent;
    private double price;
    private String supplier;
    private int inStock;
    

    public BottleDTO() {

    }

    public void getId(final int id) {
        this.id = id;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public Double getVolume() {
        return this.volume;
    }

    public void setVolume(final double volume) {
        this.volume = volume;
    }

    public Boolean getIsAlcoholic() {
        return this.isAlcoholic;
    }

    public void setIsAlcoholic(final boolean isAlcoholic) {
        this.isAlcoholic = isAlcoholic;
    }

    public Double getVolumePercent() {
        return this.volumePercent;
    }

    public void setVolumePercent(final double volumePercent) {
        this.volumePercent = volumePercent;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(final Double price) {
        this.price = price;
    }

    public String getSupplier() {
        return this.supplier;
    }

    public void setSupplier(final String supplier) {
        this.supplier = supplier;
    }

    public Integer getInStock() {
        return this.inStock;
    }

    public void setInStock(final Integer inStock) {
        this.inStock = inStock;
    }

    public String toString() {
        return this.id + "";
    }

}
