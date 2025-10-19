package de.uniba.dsg.jaxrs.model;

public class BeverageRequest {
    private int beverageId;
    private BeverageType type;
    private int quantity; 

    public BeverageRequest(int beverageId, BeverageType type, int quantity) {
        this.beverageId = beverageId;
        this.type = type;
        this.quantity = quantity;
    }

    public int getBeverageId() {
        return beverageId;
    }

    public void setBeverageId(int beverageId) {
        this.beverageId = beverageId;
    }

    public BeverageType getType() {
        return type;
    }

    public void setType(BeverageType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
