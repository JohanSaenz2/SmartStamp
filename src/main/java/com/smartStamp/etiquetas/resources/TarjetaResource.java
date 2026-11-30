package com.smartStamp.etiquetas.resources;

import java.util.List;

import org.hibernate.annotations.Parameter;

import com.smartStamp.etiquetas.application.AuditoriaService;
import com.smartStamp.etiquetas.application.TarjetaService;
import com.smartStamp.etiquetas.domain.model.AuditoriaDescuento;
import com.smartStamp.etiquetas.domain.model.Tarjeta;
import com.smartStamp.etiquetas.dto.AcumularRequest;
import com.smartStamp.etiquetas.dto.DescuentoRequest;
import com.smartStamp.etiquetas.dto.TarjetaDto;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/tags")
@Produces(MediaType.APPLICATION_JSON)
public class TarjetaResource {

    @Inject
    private TarjetaService tarjetaService;

    @Inject
    private AuditoriaService auditoriaService;

    @GET
    @Path("/{tagID}")
    public TarjetaDto obtener(@PathParam("tagID") @Pattern(regexp = "[A-Za-z0-9]{12}") String tagId) {
        Tarjeta tjer = tarjetaService.findByUID(tagId);
        if (tjer == null) {
            throw new NotFoundException("Tarjeta no encontrada con ID: " + tagId);
        }
        return new TarjetaDto(tjer.getUserID(), tjer.getComprasAcumuladas());
    }

     @POST
    @Path("/{tagID}/descontar")
    @Consumes(MediaType.APPLICATION_JSON)
    public TarjetaDto descontar(
            @PathParam("tagID") @Pattern(regexp = "[A-Za-z0-9]{12}", message = "El tagID debe tener 12 caracteres alfanuméricos") String tagId,
            @Valid @NotNull DescuentoRequest request) {
        return tarjetaService.descontar(tagId, request);
    }

    @GET
    @Path("/auditoria")
    public List<AuditoriaDescuento> auditoria() {
        return auditoriaService.listar();
    }

    @POST
    @Path("/{tagID}/acumular")
    @Consumes(MediaType.APPLICATION_JSON)
    public TarjetaDto acumular(
            @PathParam("tagID") @Pattern(regexp = "[A-Za-z0-9]{12}", message = "El tagID debe tener 12 caracteres alfanuméricos") String tagId,
            @Valid @NotNull AcumularRequest request) {
        return tarjetaService.acumular(tagId, request.codigo());
    }
}
