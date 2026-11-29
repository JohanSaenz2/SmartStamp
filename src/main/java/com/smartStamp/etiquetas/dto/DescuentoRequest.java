package com.smartStamp.etiquetas.dto;

import jakarta.validation.constraints.Min;

public record DescuentoRequest(
    @Min(message = "La cantidad a descontar debe ser minimo 1", value = 1)
    int cantidad, 
    String codigo) {

    /*Permite usar el dto desde codigo para pruebas sin necesidad de un código */
    public DescuentoRequest(int cantidad){
        this(cantidad, null);
    }
}
