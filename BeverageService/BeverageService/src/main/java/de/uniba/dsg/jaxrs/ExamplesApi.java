package de.uniba.dsg.jaxrs;

import de.uniba.dsg.jaxrs.dto.BottleListXml;
import de.uniba.dsg.jaxrs.dto.CrateListXml;
import de.uniba.dsg.jaxrs.provider.GlobalApiExceptionMapper;
import de.uniba.dsg.jaxrs.resources.BeverageResources;
import de.uniba.dsg.jaxrs.resources.HelloResource;
import de.uniba.dsg.jaxrs.resources.customers.CustomerOrderResource;
import de.uniba.dsg.jaxrs.resources.employees.EmployeeBeverageResource;
import de.uniba.dsg.jaxrs.resources.employees.EmployeeProcessOrderResource;
import de.uniba.dsg.jaxrs.provider.CustomConstraintViolationExceptionMapper;
import de.uniba.dsg.jaxrs.rest.SwaggerUI;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import org.glassfish.jersey.jackson.JacksonFeature;

import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class ExamplesApi extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        final Set<Class<?>> resources = new HashSet<>();

        resources.add(HelloResource.class);
        resources.add(BeverageResources.class);

        // Customer resources
        resources.add(CustomerOrderResource.class);

        // Employee resources
        resources.add(EmployeeBeverageResource.class);
        resources.add(EmployeeProcessOrderResource.class);

        resources.add(JacksonFeature.class);
        resources.add(SwaggerUI.class);

        resources.add(CrateListXml.class);
        resources.add(BottleListXml.class);

        // Add any other resources or providers here
        resources.add(CustomConstraintViolationExceptionMapper.class); // Uncomment if you have a custom exception mapper
        resources.add(GlobalApiExceptionMapper.class);

        return resources;
    }
}
