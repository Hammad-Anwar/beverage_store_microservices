package de.uniba.dsg.jaxrs.model.dto;

import java.util.ArrayList;
import java.util.List;

import de.uniba.dsg.jaxrs.model.*;

import java.net.URI;
import jakarta.json.bind.annotation.JsonbTypeInfo;

@JsonbTypeInfo
public interface BeverageDTO {

    public Beverage convert();
	    
    public static List<BeverageDTO> marshall(final List<Beverage> beverageList, final URI baseUri) {
        final List<BeverageDTO> beverages = new ArrayList<BeverageDTO>();
        for (final Beverage beverage : beverageList) {
            if (beverage instanceof Bottle) {
                beverages.add(new BottleDTO((Bottle) beverage));
            } else {
                final Crate crate = (Crate) beverage;
                beverages.add(new CrateDTO((Crate) beverage, crate.getBottle()));
            }
        }
        return beverages;

    }

    public static BeverageDTO marshall(final Beverage beverage, final URI baseUri) {
        if (beverage instanceof Bottle) {
            return new BottleDTO((Bottle) beverage);
        } else {
            final Crate crate = (Crate) beverage;
            return new CrateDTO((Crate) beverage, crate.getBottle());
        }
    }

}