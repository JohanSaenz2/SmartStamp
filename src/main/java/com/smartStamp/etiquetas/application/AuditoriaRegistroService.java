package com.smartStamp.etiquetas.application;

import java.util.List;

import com.smartStamp.etiquetas.domain.model.AuditoriaRegistro;
import com.smartStamp.etiquetas.domain.repository.AuditoriaRegistroRepository;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;

@Singleton
public class AuditoriaRegistroService {

    @Inject
    private AuditoriaRegistroRepository repo;

    @Transactional 
    public void registrarCodigo(AuditoriaRegistro registro) {
        this.repo.persist(registro);
    }

    public List<AuditoriaRegistro> listarResgitrosPorTarjeta(Long tarjeta){
        return this.repo.listaRegistros(tarjeta);
    }


}
