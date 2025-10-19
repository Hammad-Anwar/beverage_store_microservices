package de.uniba.dsg.jaxrs.service;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.dto.customer.OrderDetailsDto;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import java.util.List;
import java.util.stream.Collectors;

public class BeverageService
{
    private final DB db = DB.getInstance();
    public static final BeverageService instance = new BeverageService();

    public List<Bottle> getBottles(String query, Double minPrice, Double maxPrice) {
        return db.getBottles().stream()
                .filter(b -> query == null || b.getName().toLowerCase().contains(query.toLowerCase()))
                .filter(b -> minPrice == null || b.getPrice() >= minPrice)
                .filter(b -> maxPrice == null || b.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public List<Crate> getCrates(String query, Double minPrice, Double maxPrice) {
        return db.getCrates().stream()
                .filter(c -> query == null || c.getBottle().getName().toLowerCase().contains(query.toLowerCase()))
                .filter(c -> minPrice == null || c.getPrice() >= minPrice)
                .filter(c -> maxPrice == null || c.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    // Get All orders
    public List<OrderDetailsDto> getAllOrders() {
        return db.getOrders().stream()
                .map(OrderMapper::toOrderDetailsDto)
                .collect(Collectors.toList());
    }

    // Retrieve one order by its numeric ID
    public OrderDetailsDto getOrder(int id) {
        return db.getOrders().stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst()
                .map(OrderMapper::toOrderDetailsDto)    // static method reference
                .orElse(null);
    }

    // For Pagination of bottles and crates
    // Using generics type T to handle both Bottle and Crate types
    public static <T> List<T> findPaginated(List<T> fullList, int perPage, int pageNumber) {
        if (perPage <= 0) {
            perPage = 1;
        }
        if (pageNumber <= 0) {
            pageNumber = 1;
        }

        int lowerBound = Math.min(perPage * (pageNumber - 1), fullList.size());
        int upperBound = Math.min(perPage * pageNumber, fullList.size());

        return fullList.subList(lowerBound, upperBound);
    }


    // Get the total number of bottles
    public int getBottleSize() {
        return db.getBottles().size();
    }

    // Get the total number of crates
    public int getCrateSize() {
        return db.getCrates().size();
    }

    // Return total number of orders.
    public int getOrderCount() {
        return db.getOrders().size();
    }

}
