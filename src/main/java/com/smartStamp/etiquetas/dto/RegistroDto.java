package com.smartStamp.etiquetas.dto;

import java.time.LocalDateTime;

import com.smartStamp.etiquetas.domain.model.Codigo;
import com.smartStamp.etiquetas.domain.model.Tarjeta;

public record RegistroDto (Tarjeta tarjeta, Codigo codigo, LocalDateTime fechaCreacion) {

}
