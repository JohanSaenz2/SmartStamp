package com.smartStamp.etiquetas.domain.repository;

import java.util.List;

import com.smartStamp.etiquetas.domain.model.AuditoriaDescuento;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.inject.Singleton;

@Singleton 
public class AuditoriaRepository implements PanacheRepository<AuditoriaDescuento>{

    public List<AuditoriaDescuento> listarReciente(){
        return list("ORDER BY fecha DESC");
    }

    public List<AuditoriaDescuento> findByTagId(String tagId){
        return list("tagId", tagId);
    }

}
