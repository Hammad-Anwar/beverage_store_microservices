package de.uniba.dsg.jaxrs;

import java.util.HashSet;
import java.util.Set;

import de.uniba.dsg.jaxrs.get.ReadAll;
import de.uniba.dsg.jaxrs.health.Liveness;
import de.uniba.dsg.jaxrs.health.Readiness;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;

@ApplicationPath("/")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BeverageApi extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(ReadAll.class);
        resources.add(Liveness.class);
        resources.add(Readiness.class);
        return resources;
    }
}
