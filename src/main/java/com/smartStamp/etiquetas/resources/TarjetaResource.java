package com.smartStamp.etiquetas.resources;

import org.hibernate.annotations.Parameter;

import com.smartStamp.etiquetas.application.TarjetaService;
import com.smartStamp.etiquetas.domain.model.Tarjeta;
import com.smartStamp.etiquetas.dto.TarjetaDto;

import jakarta.inject.Inject;
import jakarta.validation.constraints.Pattern;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/tags")
@Produces(MediaType.APPLICATION_JSON)
public class TarjetaResource {

    @Inject
    private TarjetaService tarjetaService;

    @GET
    @Path("/{tagID}")
    public TarjetaDto obtener(@PathParam("tagID") @Pattern(regexp = "[A-Za-z0-9]{12}") String tagId) {
        Tarjeta tjer = tarjetaService.findByUID(tagId);
        TarjetaDto trj = new TarjetaDto(tjer.getUserID(), tjer.getComprasAcumuladas());
        return trj;
    }

}
