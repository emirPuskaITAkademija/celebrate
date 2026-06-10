package com.academy.celebrate.application.rest.town;

import com.academy.celebrate.application.ejb.town.Town;
import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;

/**
 *
 *
 * <p>
 * CODE FIRST APPROACH
 * </p>
 * HTTP operacije
 * <p>
 * 1. POST
 * 2. GET
 * 3.
 * 3.1 PUT potpuni replacement starog resursa
 * 3.2 PATCH djelimični replacement starog resursa
 * <p>
 * 4. DELETE
 * <p>
 * TownRestService - mora primiti i interpretirati ove HTTP zahtjeve
 * koji će doći na isti PATH ili URL  @Path("/towns").
 * Ova klasa ih mora povezati sa DB operacijama preko EJB TownServiceLocal.
 * <p>
 * DB operacijama
 * <p>
 * 1. CREATE DB operacijom
 * 2. FIND DB operacijom
 * 3.1 UPDATE DB operacijom
 * 4. DELETE DB operacijom
 *
 *
 */


@Path("/towns")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TownRestService {

    // "Razdvoji kreiranje objekata od njihovog korištenja"
    //DI - EJB container kreira objekat i kreiran objekat mi samo injektujemo u našu klasu
    //DI Dependency Injection(CDI)
    @Inject
    private TownServiceLocal townService;

    // koristi se za pristup JAX-RS runtime kontekstu odnosno informacijama o trenutnom zahtjevu
    @Context
    private UriInfo uriInfo;

    /**
     * Povezujemo :
     * <li>1. HTTP POST</li>
     * <lI>2. DB create</lI>
     *
     * @param town
     * @return response(HEADER / BODY)
     */
    @POST
    public Response create(Town town) {
        //validacija
        if (town == null || town.getName() == null || town.getName().isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Town name is required")
                    .build();
        }
        // HTTP POST /towns => DB create
        townService.create(town);
        // 201 CREATED resource
        // location tog novokreiranog resursa URL
        // http://localhost:8080/api/towns/21
        // http://localhost:8080/celebrate/api/towns/21
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(town.getId()))
                .build();
        // HEADER : location ispravan 201 status created ..BODY entity JSON
        return Response.created(location)
                .entity(town)
                .build();
    }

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


    /**
     * <li>1. HTTP PUT </li>
     * <li>2. DB update</li>
     */
    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, Town town) {
        Town existingTown = townService.find(id);
        if (existingTown == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Town with id = " + id + " was not found")
                    .build();
        }
        town.setId(id);
        townService.edit(town);
        return Response.status(Response.Status.OK)
                .entity(town)
                .build();
    }


    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        Town existingTown = townService.find(id);
        if (existingTown == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Town with id = " + id + " was not found")
                    .build();
        }
        townService.delete(existingTown);
        return Response.status(Response.Status.NO_CONTENT)
                .build();
    }
}
