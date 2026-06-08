package com.academy.celebrate.application.rest.town;

import com.academy.celebrate.application.ejb.town.Town;
import com.academy.celebrate.application.ejb.town.TownService;
import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

//JSON
//URL: http://localhost:8080/celebrate(BASE_URL) + REST config(/api) + Path
@Path("/towns")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TownRestService {

    @Inject
    private TownServiceLocal townService;

    //HTTP GET http://localhost:8080/celebrate/api/towns
    @GET
    public List<Town> findAll() {
        List<Town> towns = townService.findAll();
        return towns;
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") int id) {
        Town town = townService.find(id);
        if (town == null) {
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .build();
        }
        return Response.ok(town).build();
    }

    @POST
    public Response create(Town town) {
        townService.create(town);

        //201 CREATED
        return Response
                .created(URI.create("/api/towns/" + town.getId()))
                .entity(town)
                .build();
    }
}
