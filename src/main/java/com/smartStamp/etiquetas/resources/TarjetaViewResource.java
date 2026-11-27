package com.smartStamp.etiquetas.resources;

import java.net.URI;

import jakarta.validation.constraints.Pattern;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/t")
public class TarjetaViewResource {
    @GET
    @Path("/{tagID}")
    public Response abrir(@PathParam("tagID") @Pattern(regexp = "[A-Za-z0-9]{12}") String tagId) {
        return Response.seeOther(URI.create("/tarjeta.html?id=" + tagId)).build();
    }
}
