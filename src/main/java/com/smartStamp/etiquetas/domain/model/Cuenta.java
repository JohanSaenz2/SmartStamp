package com.smartStamp.etiquetas.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "cuentas")
public class Cuenta {
    @Id
    @SequenceGenerator(name = "ct_seq", sequenceName = "ct_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ct_seq")
    @Column(name = "ct_id")
    private Long id;
    @Column(name = "ct_usuario", nullable = false, unique = true)
    private String usuario;
    @Column(name = "ct_password", nullable = false)
    private String passwordHash;
    @Column(name = "ct_correo", nullable = false, unique = true)
    private String correo;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "ct_tarjeta", nullable = false, unique = true)
    private Tarjeta tarjeta;
    @Column(name = "ct_activo", nullable = false)
    private Boolean activo;

    public Cuenta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

}
