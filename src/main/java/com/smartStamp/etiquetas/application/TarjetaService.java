package com.smartStamp.etiquetas.application;

import java.time.LocalDateTime;
import java.util.List;

import com.smartStamp.etiquetas.domain.model.Codigo;
import com.smartStamp.etiquetas.domain.model.Tarjeta;
import com.smartStamp.etiquetas.domain.repository.CodigoRepository;
import com.smartStamp.etiquetas.domain.repository.TarjetaRepository;
import com.smartStamp.etiquetas.dto.DescuentoRequest;
import com.smartStamp.etiquetas.dto.TarjetaDto;
import com.smartStamp.etiquetas.interceptor.Auditoria;
import com.smartStamp.etiquetas.util.GenerarCodigo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
@Transactional
public class TarjetaService {
    @Inject
    private TarjetaRepository repo;

    @Inject
    private CodigoRepository codigoRepository;

    @Inject
    private GenerarCodigo generarCodigo;

    public Tarjeta crearTarjeta() {
        Tarjeta trj = new Tarjeta();
        trj.setComprasAcumuladas(0);
        trj.setUID(this.generarCodigo.generarTagID());
        trj.setUserID(this.generarCodigo.generarUserID());
        guardar(trj);
        System.out.println(
                "[TrjService]: La tarjeta se ha creado correctamente con los siguientes datos: " + trj.toString());
        return trj;
    }

    private void guardar(Tarjeta tarjeta) {
        this.repo.persist(tarjeta);
    }

    public Tarjeta buscarUserID(String id) {
        return this.repo.findByUserID(id).orElse(null);
    }

    public Tarjeta findByUID(String id) {
        return this.repo.findByUID(id).orElse(null);
    }

    public List<Tarjeta> listarTarjetas() {
        return repo.listar();
    }

    private void validarConsumirCodigo(String codigo) {
        Codigo c1 = this.codigoRepository.findByCodeForUpdate(codigo)
                .orElseThrow(() -> new NotFoundException("Codigo no encontrado: " + codigo));

        if (!"pendiente".equalsIgnoreCase(c1.getEstado())) {
            throw new WebApplicationException("El código no está pendiente", Response.Status.CONFLICT);
        }

        if (c1.getFechaExpiracion() != null && LocalDateTime.now().isAfter(c1.getFechaExpiracion())) {
            throw new WebApplicationException("El código ha expirado", Response.Status.CONFLICT);
        }

        c1.setEstado("usado");

    }

    @Auditoria
    public TarjetaDto descontar(String tagId, DescuentoRequest request) {

        Tarjeta tarjeta = this.repo.findByUIDForUpdate(tagId)
                .orElseThrow(() -> new NotFoundException("Tarjeta no encontrada: " + tagId));

        if (tarjeta.getComprasAcumuladas() < request.cantidad()) {
            throw new WebApplicationException("Saldo insuficiente", Response.Status.CONFLICT);
        }

        if (request.codigo() != null && !request.codigo().isBlank()) {
            validarConsumirCodigo(request.codigo());
        }

        tarjeta.setComprasAcumuladas(tarjeta.getComprasAcumuladas() - request.cantidad());

        return new TarjetaDto(tarjeta.getUserID(), tarjeta.getComprasAcumuladas());
    }

    @Transactional
    public TarjetaDto acumular(String tagId, String codigo) {
        Tarjeta tarjeta = this.repo.findByUIDForUpdate(tagId)
                .orElseThrow(() -> new NotFoundException("Tarjeta no encontrada: " + tagId));

        validarConsumirCodigo(codigo);

        tarjeta.setComprasAcumuladas(tarjeta.getComprasAcumuladas() + 1);

        return new TarjetaDto(tarjeta.getUserID(), tarjeta.getComprasAcumuladas());
    }
}
