package com.smartStamp.etiquetas.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity 
@Table(name = "auditoria_descuentos")
public class AuditoriaDescuento {

    @Id 
    @SequenceGenerator(name = "auditoria_seq", sequenceName = "auditoria_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "auditoria_seq")
    @Column(name = "aud_id")
    private Integer id;

    @Column(name = "aud_uuid")
    private String audId;

    @Column(name = "aud_fecha")
    private LocalDateTime fecha;
    
    @Column(name = "aud_tag_id")
    private String tagId;

    @Column(name = "aud_cantidad_descuento")
    private int cantidadDescuento;

    @Column(name = "aud_exito")
    private boolean exito;

    @Column(name = "aud_saldo_restante")
    private Integer saldoRestante;

    @Column(name = "aud_detalle")
    private String detalle;

    public AuditoriaDescuento(String audId, LocalDateTime fecha, String tagId, int cantidadDescuento, boolean exito,
            Integer saldoRestante, String detalle) {
        this.audId = audId;
        this.fecha = fecha;
        this.tagId = tagId;
        this.cantidadDescuento = cantidadDescuento;
        this.exito = exito;
        this.saldoRestante = saldoRestante;
        this.detalle = detalle;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAudId() {
        return audId;
    }

    public void setAudId(String audId) {
        this.audId = audId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getTagId() {
        return tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public int getCantidadDescuento() {
        return cantidadDescuento;
    }

    public void setCantidadDescuento(int cantidadDescuento) {
        this.cantidadDescuento = cantidadDescuento;
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public Integer getSaldoRestante() {
        return saldoRestante;
    }

    public void setSaldoRestante(Integer saldoRestante) {
        this.saldoRestante = saldoRestante;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return "AuditoriaDescuento [id=" + id + ", audId=" + audId + ", fecha=" + fecha + ", tagId=" + tagId
                + ", cantidadDescuento=" + cantidadDescuento + ", exito=" + exito + ", saldoRestante=" + saldoRestante
                + ", detalle=" + detalle + "]";
    }

    
}
