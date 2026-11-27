package com.smartStamp.etiquetas.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarjetas")
public class Tarjeta {
    @Id
    @SequenceGenerator(name = "trj_seq", sequenceName = "trj_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "trj_seq")
    @Column(name = "trj_id")
    private long id;
    @Column(name = "trj_tag_id")
    private String UID;
    @Column(name = "trj_compras_acumuladas")
    private int comprasAcumuladas;
    @Column(name = "trj_user_id")
    private String userID;

    public Tarjeta() {
    }

    @Override
    public String toString() {
        return "UID=" + UID + ", comprasAcumuladas=" + comprasAcumuladas + ", userID=" + userID
                + "]";
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String uID) {
        UID = uID;
    }

    public int getComprasAcumuladas() {
        return comprasAcumuladas;
    }

    public void setComprasAcumuladas(int comprasAcumuladas) {
        this.comprasAcumuladas = comprasAcumuladas;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

}
