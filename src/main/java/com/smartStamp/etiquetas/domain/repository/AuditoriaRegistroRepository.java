package com.smartStamp.etiquetas.domain.repository;

import java.util.List;

import com.smartStamp.etiquetas.domain.model.AuditoriaRegistro;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.inject.Singleton;

@Singleton
public class AuditoriaRegistroRepository implements PanacheRepository<AuditoriaRegistro> {

    public List<AuditoriaRegistro> listaRegistros(Long tarjeta) {
        return list("tarjeta.id", tarjeta);
    }
}
