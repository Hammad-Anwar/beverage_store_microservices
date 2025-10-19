package de.uniba.dsg.jaxrs.model;

public interface Beverage {
    int getId();
    double getPrice();
    int getInStock();
    void setInStock(int inStock);
}
