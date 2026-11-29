package com.smartStamp.etiquetas.domain.repository;

import java.util.List;
import java.util.Optional;

import com.smartStamp.etiquetas.domain.model.Tarjeta;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.LockModeType;

@ApplicationScoped
public class TarjetaRepository implements PanacheRepository<Tarjeta> {

    public Optional<Tarjeta> findByUserID(String id) {
        return Optional.ofNullable(find("userID", id).firstResult());
    }

    public Optional<Tarjeta> findByUID(String id) {
        return find("UID", id).firstResultOptional();    
    }

    /*cuando dos personas leen la tarjeta al mismo tiempo o pasa dos veces rapido
     ambas leen el mismo saldo y descuentan lo mismo
     este metodo bloquea la fila hasta que la primera peticion termine*/
    public Optional<Tarjeta> findByUIDForUpdate(String id) {
        return find("UID", id).withLock(LockModeType.PESSIMISTIC_WRITE).firstResultOptional();
    }

    public List<Tarjeta> listar(){
        return listAll();
    }
}
