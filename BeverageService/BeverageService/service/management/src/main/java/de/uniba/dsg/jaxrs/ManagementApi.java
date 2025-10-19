package de.uniba.dsg.jaxrs;

import java.util.HashSet;
import java.util.Set;

import de.uniba.dsg.jaxrs.delete.Delete;
import de.uniba.dsg.jaxrs.get.ReadAll;
import de.uniba.dsg.jaxrs.get.ReadSingle;
import de.uniba.dsg.jaxrs.health.Liveness;
import de.uniba.dsg.jaxrs.post.Create;
import de.uniba.dsg.jaxrs.put.Update;
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;

@ApplicationPath("/")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ManagementApi extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(ValidationExceptionMapper.class); 
        resources.add(Liveness.class);
        resources.add(ReadAll.class);
        resources.add(ReadSingle.class);
        resources.add(Create.class);
        resources.add(Delete.class);
        resources.add(Update.class);
        return resources;
    }
}
