package com.smartStamp.etiquetas.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Data 
@Entity
@Table(name = "auditoria_registros")
public class AuditoriaRegistro {
    @Id
    @SequenceGenerator(name = "seq_add_registro", sequenceName = "seq_add_registro", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_add_registro")
    @Column(name = "aud_rgt_id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aud_rgt_tarjeta_id", nullable = false)
    private Tarjeta tarjeta;
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aud_rgt_codigo_id", nullable = false, unique = true)
    private Codigo codigo;
    @Column(name = "aud_rgt_fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

}