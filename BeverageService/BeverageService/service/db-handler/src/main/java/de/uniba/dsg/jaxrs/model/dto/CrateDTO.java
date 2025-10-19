package de.uniba.dsg.jaxrs.model.dto;

import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

import org.bson.types.ObjectId;

import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.model.error.ResponseException;

public class CrateDTO implements BeverageDTO {
    private ObjectId id;

    private int identifier;
    private Bottle bottle;
    private int bottleIdentifier;
    private int noOfBottles;
    private double price;
    private int inStock;

    public CrateDTO() {

    }

    public CrateDTO(final Crate crate, final Bottle bottle) {
        this.identifier = crate.getId();
        this.bottle = bottle;
        this.bottleIdentifier = crate.getBottleId();
        this.noOfBottles = crate.getNoOfBottles();
        this.price = crate.getPrice();
        this.inStock = crate.getInStock();
    }

    public CrateDTO(final Crate crate) {
        this.identifier = crate.getId();
        this.bottleIdentifier = crate.getBottleId();
        this.noOfBottles = crate.getNoOfBottles();
        this.price = crate.getPrice();
        this.inStock = crate.getInStock();
    }

    public static List<CrateDTO> marshall(final List<Crate> crateList) {
        final List<CrateDTO> crates = new ArrayList<>();
        for (final Crate crate : crateList) {
            Bottle bottle = crate.getBottle();
            if (bottle.getId() == 0) {
                throw new ResponseException("This bottle doesn't exist", Response.Status.NOT_ACCEPTABLE);
            }
            Bottle bottleDTO = crate.getBottle();
            crates.add(new CrateDTO(crate, bottleDTO));
        }
        return crates;
    }

    public ObjectId getId() {
        return this.id;
    }

    public void setId(final ObjectId id) {
        this.id = id;
    }

    public void setIdentifier(final int identifier) {
        this.identifier = identifier;
    }

    public int getIdentifier() {
        return this.identifier;
    }

    public void setBottleIdentifier(final int bottleIdentifier) {
        this.bottleIdentifier = bottleIdentifier;
    }

    public int getBottleIdentifier() {
        return this.bottleIdentifier;
    }


    public Bottle getBottle() {
        return bottle;
    }

    public void setBottle(Bottle bottle) {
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

    @Override
    public Crate convert() {
        return new Crate(this.identifier, this.bottle, this.bottleIdentifier, this.noOfBottles, this.price, this.inStock);
    }

    public Crate convert(final Bottle bottle) {
        return new Crate(this.identifier, bottle,  this.bottleIdentifier, this.noOfBottles, this.price, this.inStock);
    }
}
