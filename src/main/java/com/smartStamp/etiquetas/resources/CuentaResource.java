package com.smartStamp.etiquetas.resources;

import org.jboss.resteasy.reactive.ResponseStatus;

import com.smartStamp.etiquetas.application.CuentaService;
import com.smartStamp.etiquetas.application.TarjetaService;
import com.smartStamp.etiquetas.domain.model.Cuenta;
import com.smartStamp.etiquetas.dto.CuentaRequest;
import com.smartStamp.etiquetas.dto.CuentaResponse;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/api/cuentas")
public class CuentaResource {

    @Inject
    private CuentaService cuentaService;
    @Inject
    private TarjetaService tarjetaService;

    @POST
    @Transactional
    @ResponseStatus(201)
    public CuentaResponse crearCuenta(CuentaRequest ctu) {
        Cuenta ct = new Cuenta();
        ct.setUsuario(ctu.usuario());
        ct.setCorreo(ctu.correo());
        ct.setPasswordHash(BcryptUtil.bcryptHash(ctu.password()));
        ct.setTarjeta(this.tarjetaService.crearTarjeta());
        ct.setActivo(true);
        this.cuentaService.guardar(ct);
        CuentaResponse ctResponse = new CuentaResponse(ct.getUsuario(), ct.getCorreo(), ct.getTarjeta(), true);
        return ctResponse;
    }

    @GET
    @Path("/{user}")
    public CuentaResponse consultar(@PathParam("user") String user) {
        Cuenta ct = this.cuentaService.buscarPorUsuario(user)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));

        return new CuentaResponse(ct.getUsuario(), ct.getCorreo(), ct.getTarjeta(),
                ct.getActivo());

    }

    @PUT
    @Path("/{tagID}/estado") 
    @Transactional
    public CuentaResponse actualizar(@PathParam("tagID") String tagID, CuentaRequest ctu) {
        var ct = cuentaService.actualizarEstado(tagID, ctu)
                .orElseThrow(() -> new NotFoundException("Tag no encontrado"));
        return new CuentaResponse(ct.getUsuario(), ct.getCorreo(), ct.getTarjeta(), ct.getActivo());
    }

    private boolean autentificar(String usuario, String password) {
        Cuenta ct = cuentaService.buscarPorUsuario(usuario)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
        ;
        if (ct == null)
            return false;
        return BcryptUtil.matches(password, ct.getPasswordHash());
    }
}
