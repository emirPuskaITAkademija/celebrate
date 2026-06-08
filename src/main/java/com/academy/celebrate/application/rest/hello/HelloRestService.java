package com.academy.celebrate.application.rest.hello;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
//http://localhost:8080/celebrate/api/hello
@Path("/hello")
public class HelloRestService {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello(){
        return "Hello World!";
    }
}
