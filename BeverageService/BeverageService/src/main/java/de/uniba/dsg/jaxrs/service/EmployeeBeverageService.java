package de.uniba.dsg.jaxrs.service;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.dto.BottleDto;
import de.uniba.dsg.jaxrs.dto.CrateDto;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class EmployeeBeverageService {

    private final DB db = DB.getInstance();
    public static final EmployeeBeverageService instance = new EmployeeBeverageService();
    private int nextBottleId;
    private int nextCrateId;


    public EmployeeBeverageService()
    {

        // Find the max ID from existing bottles
        this.nextBottleId = db.getBottles().stream()
                .mapToInt(Bottle::getId)
                .max()
                .orElse(0) + 1;

        // Find the max ID from existing crates
        this.nextCrateId = db.getCrates().stream()
                .mapToInt(Crate::getId)
                .max()
                .orElse(0) + 1;

    }

    // Get the total number of bottles
    public int getBottleSize() {
        return db.getBottles().size();
    }

    // Get the total number of crates
    public int getCrateSize() {
        return db.getCrates().size();

    }


    // ******************************* Bottle related methods ********************************
    //find all bottles
    public List<Bottle> findAllBottles() {
        return db.getBottles();
    }

    //find a bottle by its ID
    public Optional<Bottle> findBottleById(int id) {
        return db.getBottles().stream()
                .filter(b -> b.getId() == id)
                .findFirst();
    }

    // get the next available Bottle ID
    public synchronized int getNextBottleId() {
        return nextBottleId++;
    }


    // Create a new Bottle
    public Bottle addBottle(Bottle bottle) {
        if (findBottleById(bottle.getId()).isPresent()) {
            throw new IllegalArgumentException(String.format("A bottle with id %d already exists", bottle.getId()));
        } else {
            db.getBottles().add(bottle);
            return bottle;
        }
    }


    // Update an existing Bottle by its ID
    public void updateBottleById (int id, Bottle bottle) {

        // Check if the bottle with the given ID exists
        int index = IntStream.range(0, getBottleSize()).filter(i -> db.getBottles().get(i).getId() == id)
                .findFirst()
                .orElse(-1);

        // If the index is -1, it means the bottle does not exist
        // Otherwise, update the bottle's details
        if (index == -1) {
            throw new IllegalArgumentException(String.format("A bottle with id %d does not exist", id));
        } else {
            Bottle bottleToChange = db.getBottles().get(index);
            bottleToChange.setName(bottle.getName());
            bottleToChange.setPrice(bottle.getPrice());
            bottleToChange.setInStock(bottle.getInStock());
            bottleToChange.setVolume(bottle.getVolume());
            bottleToChange.setAlcoholic(bottle.isAlcoholic());
            bottleToChange.setVolumePercent(bottle.getVolumePercent());
            bottleToChange.setSupplier(bottle.getSupplier());
            db.getBottles().set(index, bottleToChange);
        }
    }

    //Map a BottleDto to a Bottle object
    public BottleDto mapBottleToDto(Bottle bottle) {
        BottleDto dto = new BottleDto();
        dto.setId(bottle.getId());
        dto.setName(bottle.getName());
        dto.setVolume(bottle.getVolume());
        dto.setIsAlcoholic(bottle.isAlcoholic());
        dto.setVolumePercent(bottle.getVolumePercent());
        dto.setPrice(bottle.getPrice());
        dto.setSupplier(bottle.getSupplier());
        dto.setInStock(bottle.getInStock());
        return dto;
    }



    // ******************************* Crate related methods *************************
    public synchronized int getNextCrateId() {
        return nextCrateId++ ;
    }

    // Find all crates
    public List<Crate> findAllCrates() {
        return db.getCrates();
    }
    // Find a crate by its ID
    public Optional<Crate> findCrateById(int id) {
        return db.getCrates().stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    // Create a new Crate
    public Crate addCrate(Crate crate)
    {
        if (db.getCrates().stream().anyMatch(c -> c.getId() == crate.getId()))
        {
            throw new IllegalArgumentException(String.format("A crate with id %d already exists", crate.getId()));
        } else {
            db.getCrates().add(crate);
            return crate;
        }
    }

    // Update an existing Crate by its ID
    public void updateCrateById(int id, Crate crate) {
        // Check if the crate with the given ID exists
        int index = IntStream.range(0, getCrateSize()).filter(i -> db.getCrates().get(i).getId() == id)
                .findFirst()
                .orElse(-1);

        // If the index is -1, it means the crate does not exist
        // Otherwise, update the crate's details
        if (index == -1) {
            throw new IllegalArgumentException(String.format("A crate with id %d does not exist", id));
        } else {
            Crate crateToChange = db.getCrates().get(index);
            crateToChange.setBottle(crate.getBottle());
            crateToChange.setNoOfBottles(crate.getNoOfBottles());
            crateToChange.setPrice(crate.getPrice());
            crateToChange.setInStock(crate.getInStock());
            db.getCrates().set(index, crateToChange);
        }
    }

    // Map a Bottle to a BottleDto
    public Crate mapBottleToCrate(int id, CrateDto dto) {
        Bottle bottle = findBottleById(dto.getBottleId()).orElse(null);
        return new Crate(id,bottle, dto.getNoOfBottles(), dto.getPrice(), dto.getInStock());
    }


    // Map a Crate to a CrateDto
    public CrateDto mapCrateToDto(Crate crate) {
        CrateDto dto = new CrateDto();
        dto.setId(crate.getId());
        dto.setNoOfBottles(crate.getNoOfBottles());
        dto.setPrice(crate.getPrice());
        dto.setInStock(crate.getInStock());
        dto.setBottleId(crate.getBottle().getId());
        dto.setBottle(mapBottleToDto(crate.getBottle())); // set nested bottle
        return dto;
    }

}
