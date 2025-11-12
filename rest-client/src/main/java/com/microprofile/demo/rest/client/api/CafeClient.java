package com.microprofile.demo.rest.client.api;

import com.microprofile.demo.rest.client.model.Drink;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.Collection;
import java.util.List;

@RegisterRestClient(baseUri = "http://localhost:9080/rest-service/")
@Path("/api/cafe")

public interface CafeClient {
    @GET
    Collection<Drink> getAllDrinks();

    @GET
    @Path("/{name}")
    Drink getDrink(@PathParam("name") String name);
}
