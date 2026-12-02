package com.smartStamp.etiquetas.application;

import java.util.Optional;

import com.smartStamp.etiquetas.domain.model.Cuenta;
import com.smartStamp.etiquetas.domain.repository.CuentaRepository;
import com.smartStamp.etiquetas.dto.CuentaRequest;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaService {
    @Inject
    private CuentaRepository repo;

    public void guardar(Cuenta cuenta) {
        this.repo.persist(cuenta);
    }

    public Optional<Cuenta> buscarPorUsuario(String user) {
        return this.repo.findByUser(user);
    }

    public Optional<Cuenta> actualizarEstado(String Id,CuentaRequest ctp) {
        Optional<Cuenta> ctO = this.repo.findByIdOptional(Long.parseLong(Id));
        if (ctO.isEmpty())
            return null;
        Cuenta ct = ctO.get();
        ct.setActivo(ctp.activo());
        return Optional.ofNullable(ct);
    }


}
