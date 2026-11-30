package com.smartStamp.etiquetas.application;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.smartStamp.etiquetas.domain.model.AuditoriaDescuento;
import com.smartStamp.etiquetas.domain.repository.AuditoriaRepository;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;

@Singleton 
public class AuditoriaService {

    @Inject 
    private AuditoriaRepository repo;

    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public AuditoriaDescuento registrar(String tagId, int cantidadDescontada, boolean exito, Integer saldoRestante,String detalle){
        
        AuditoriaDescuento a1 = new AuditoriaDescuento(
            UUID.randomUUID().toString(), //No la incluí en los parametros pero si en el constructor
            LocalDateTime.now(), //No la incluí en los parametros pero si en el constructor
            tagId, cantidadDescontada, exito, saldoRestante, detalle);
        
            repo.persist(a1);

        return a1;
    }

    public List<AuditoriaDescuento> listar(){
        return repo.listarReciente();
    }
}
