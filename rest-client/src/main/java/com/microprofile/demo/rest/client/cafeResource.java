package com.microprofile.demo.rest.client;

import com.microprofile.demo.rest.client.api.CafeClient;
import com.microprofile.demo.rest.client.model.Drink;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.Collection;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class cafeResource {
    @Inject
    @RestClient
    private CafeClient cafeClient;

    @GET
    @Path("/getMeneu")

    public Collection<Drink> getMenue(){
        return cafeClient.getAllDrinks();
    }
    @GET
    @Path("/{name}")
    public Drink getDrinkByName(@PathParam("name") String name) {
        return cafeClient.getDrink(name);
    }
}

