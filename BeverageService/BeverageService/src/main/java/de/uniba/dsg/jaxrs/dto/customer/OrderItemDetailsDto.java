package de.uniba.dsg.jaxrs.dto.customer;

public class OrderItemDetailsDto {

    private int beverageId;
    private String type;
    private String name;
    private String supplier;
    private int quantity;
    private Double alcoholPercentage;
    private Integer noOfBottlesPerCrate;

    public OrderItemDetailsDto() { }

    public int getBeverageId() {
        return beverageId;
    }

    public void setBeverageId(int beverageId) {
        this.beverageId = beverageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Double getAlcoholPercentage() {
        return alcoholPercentage;
    }

    public void setAlcoholPercentage(Double alcoholPercentage) {
        this.alcoholPercentage = alcoholPercentage;
    }

    public Integer getNoOfBottlesPerCrate() {
        return noOfBottlesPerCrate;
    }

    public void setNoOfBottlesPerCrate(Integer noOfBottlesPerCrate) {
        this.noOfBottlesPerCrate = noOfBottlesPerCrate;
    }
}
