package de.uniba.dsg.jaxrs.model.dto;

import de.uniba.dsg.jaxrs.model.Bottle;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "bottlePostDto")
@XmlType(propOrder = {"name", "volume", "isAlcoholic", "volumePercent", "price", "supplier", "inStock"})
public class BottlePostDTO implements BeveragePostDTO{
    
    @XmlElement(required = true)
    @NotNull(message = "Name is required")
    private String name;

    @XmlElement(required = true)
    @Positive(message = "Volume must be greater than 0")
    @NotNull(message = "Volume is required")
    private double volume;


    @XmlElement(required = true)
    private boolean isAlcoholic;

    @XmlElement(required = true)
    @Positive(message = "Volume Percent must be greater than 0")
    private double volumePercent;

    @XmlElement(required = true)
    @Positive(message = "Price must be greater than 0")
    private double price;
    
    @XmlElement(required = true)
    @NotNull(message = "Supplier is required")
    private String supplier;
    
    @XmlElement(required = true)
    private int inStock;
    
    public BottlePostDTO() {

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

    public String getPrice() {
        return this.supplier;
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
    public Bottle unmarshall() {
        return new Bottle(0, this.name, this.volume, this.isAlcoholic, this.volumePercent, this.price, this.supplier, this.inStock);
    }

    @Override
    public String toString() {
        return "BottlePostDTO{" +
                "name=" + this.name + '\'' +
                ", volume='" + this.volume + 
                ", isAlcoholic=" + this.isAlcoholic +
                ", price=" + this.price +
                ", supplier='" + this.supplier + '\'' +
                ", inStock='" + this.inStock +
                '}';
    }

}
