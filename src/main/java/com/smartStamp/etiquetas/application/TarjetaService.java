package com.smartStamp.etiquetas.application;

import java.util.Optional;

import com.smartStamp.etiquetas.domain.model.Tarjeta;
import com.smartStamp.etiquetas.domain.repository.TarjetaRepository;
import com.smartStamp.etiquetas.util.GenerarCodigo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TarjetaService {
    @Inject
    private TarjetaRepository repo;

    @Inject
    private GenerarCodigo generarCodigo;

    public String crearTarjeta() {
        Tarjeta trj = new Tarjeta();
        trj.setComprasAcumuladas(0);
        trj.setUID(this.generarCodigo.generarTagID());
        trj.setUserID(this.generarCodigo.generarUserID());
        guardar(trj);
        return "[TrjService]: La tarjeta se ha creado correctamente con los siguientes datos: " + trj.toString();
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
}
