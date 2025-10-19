package de.uniba.dsg.jaxrs.resources.employees;

// ##  Handles creation, price/stock updates (POST/PUT/DELETE for beverages) ##

import de.uniba.dsg.jaxrs.dto.ApiErrorResponse;
import de.uniba.dsg.jaxrs.dto.BottleDto;
import de.uniba.dsg.jaxrs.dto.CrateDto;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.service.EmployeeBeverageService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import java.util.Optional;
import java.util.logging.Logger;

@Path("/employee/beverages")
public class EmployeeBeverageResource {
    private static final Logger logger = Logger.getLogger(EmployeeBeverageResource.class.getName());
    private final EmployeeBeverageService beverageService = EmployeeBeverageService.instance;


    // ******************************* BOTTLES RESTAPI VERBS ********************************
    @POST
    @Path("/bottles")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response addNewBottle(@Valid BottleDto newBottle) {
        logger.info("POST /employee/beverages/bottles called with new bottle.");
        int nextId = beverageService.getNextBottleId(); // CAUTION: not a good way to create new ids
        Bottle bottle = new Bottle(
                nextId,
                newBottle.getName(),
                newBottle.getVolume(),
                newBottle.getIsAlcoholic(),
                newBottle.getVolumePercent(),
                newBottle.getPrice(),
                newBottle.getSupplier(),
                newBottle.getInStock()
        );
        Bottle createdBottle = beverageService.addBottle(bottle);
        logger.info("POST /employee/beverages/bottles/"+ " id: " + createdBottle.getId() + " name: " + createdBottle.getName());      // Log the created bottle's ID and name
        BottleDto responseBottleDto = beverageService.mapBottleToDto(createdBottle);
        return Response.created(UriBuilder.fromPath("/employee/beverages/bottles/{id}").build(createdBottle.getId())).entity(responseBottleDto).build();
    }

    @PUT
    @Path("/bottles/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response updateBottle(@PathParam("id") int id, @Valid BottleDto updatedBottle) {
        logger.info("PUT /employee/beverages/bottles/" + id + " called with updated bottle.");
        Optional<Bottle> findExistingBottle = beverageService.findBottleById(id);
        if (findExistingBottle.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiErrorResponse("Bottle with id " + id + " not found"))
                    .build();
        } else {
            beverageService.updateBottleById(id, new Bottle(id, updatedBottle.getName(), updatedBottle.getVolume(), updatedBottle.getIsAlcoholic(), updatedBottle.getVolumePercent(), updatedBottle.getPrice(), updatedBottle.getSupplier(), updatedBottle.getInStock()));
            Bottle updated = beverageService.findBottleById(id).get();
            BottleDto responseBottleDto = beverageService.mapBottleToDto(updated);
            return Response.ok(responseBottleDto).build();
        }
    }


    //****************************** CRATES RESTAPI VERBS ********************************

    // validate if the bottle exists and has enough stock
    private Response validateBottleForCrate(int bottleId, int requiredAmount) {
        Bottle selectedBottle = beverageService.findBottleById(bottleId).orElse(null);
        if (selectedBottle == null) {
            logger.warning("Bottle with ID " + bottleId + " not found.");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiErrorResponse("Bottle with ID " + bottleId + " not found.")).build();
        }
        if (selectedBottle.getInStock() < requiredAmount) {
            logger.warning("Not enough stock for bottle with ID " + bottleId +
                    ". Requested: " + requiredAmount + ", Available: " + selectedBottle.getInStock());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ApiErrorResponse("Not enough stock for bottle with ID " + bottleId)).build();
        }
        return null;
    }

    // Deduct the number of bottles from the stock
    private void deductBottlesFromStock(CrateDto crateObject, int requiredBottles)
    {
        int bottleId = crateObject.getBottleId();
        Bottle selectedBottle = beverageService.findBottleById(bottleId)
                .orElse(null);
        int deductedBottle;
        deductedBottle = selectedBottle.getInStock() - requiredBottles;
        System.out.println("Reserved " + requiredBottles + " bottles of (ID = " +  bottleId + "). Stock: " + selectedBottle.getInStock() + "->" + deductedBottle);
        selectedBottle.setInStock(deductedBottle);

    }


    // Create a new crate with a specific bottle and number of bottles
    @POST
    @Path("/crates")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response addNewCrate(@Valid CrateDto newCrate) {
        logger.info("POST /employee/beverages/crates called with new crate." );

        int bottleId = newCrate.getBottleId();
        Bottle selectedBottle = beverageService.findBottleById(bottleId)
                .orElse(null);

        // Validate if the bottle exists and has enough stock
        Response validationResponse = validateBottleForCrate(newCrate.getBottleId(), newCrate.getNoOfBottles());
        if (validationResponse != null) {
            return validationResponse;
        }

        // Get the next available Crate ID
        int nextId = beverageService.getNextCrateId();
        // Create the new crate
        Crate crate = beverageService.mapBottleToCrate(nextId, newCrate);

        Crate createdCrate = beverageService.addCrate(crate);
        // Deduct the number of bottles from the stock
        deductBottlesFromStock(newCrate, newCrate.getNoOfBottles());
        logger.info("POST /employee/beverages/crates/"+ " id: " + createdCrate.getId() + " bottle: " + createdCrate.getBottle().getName() + " noOfBottles: " + createdCrate.getNoOfBottles());

        CrateDto responseCrateDto = beverageService.mapCrateToDto(createdCrate);

        return Response.created(UriBuilder.fromPath("/employee/beverages/crates/{id}").build(createdCrate.getId())).entity(responseCrateDto).build();
    }


    @PUT
    @Path("/crates/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response updateCrate(@PathParam("id") int id, @Valid CrateDto updatedCrate) {
        logger.info("PUT /employee/beverages/crates/" + id + " called with updated crate.");
        Optional<Crate> findExistingCrate = beverageService.findCrateById(id);

        Response validationResponse = validateBottleForCrate(
                updatedCrate.getBottleId(),
                updatedCrate.getNoOfBottles()
        );
        if (findExistingCrate.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiErrorResponse("Crate with ID " + id + " not found."))
                    .build();
        } else if (validationResponse != null) {
            return validationResponse;
        } else {

            int bottleId = updatedCrate.getBottleId();
            Bottle selectedBottle = beverageService.findBottleById(bottleId)
                    .orElse(null);

            //System.out.printf("Bottle with ID %d found: %s%n", bottleId, selectedBottle);

            beverageService.updateCrateById(id, beverageService.mapBottleToCrate(bottleId, updatedCrate));
            // Deduct the number of bottles from the stock
            deductBottlesFromStock(updatedCrate, updatedCrate.getNoOfBottles());

            Crate updated = beverageService.findCrateById(id).get();
            CrateDto responseCrateDto = beverageService.mapCrateToDto(updated);
            return Response.ok(responseCrateDto).build();
        }


    }
}
