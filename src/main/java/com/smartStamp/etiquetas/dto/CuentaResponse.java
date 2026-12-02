package com.smartStamp.etiquetas.dto;

import com.smartStamp.etiquetas.domain.model.Tarjeta;

public record CuentaResponse(String usuario, String correo, Tarjeta tarjeta, boolean activo) {

}
