package com.smartStamp.etiquetas.domain.repository;

import java.util.Optional;

import com.smartStamp.etiquetas.domain.model.Cuenta;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.inject.Singleton;

@Singleton
public class CuentaRepository implements PanacheRepository<Cuenta> {

    public Optional<Cuenta> findByUser(String user) {
        return Optional.ofNullable(find("usuario", user).firstResult());
    }

}
