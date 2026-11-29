package com.smartStamp.etiquetas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AcumularRequest(
        @NotBlank(message = "El código es obligatorio")
        @Size(min = 8, max = 8, message = "El código debe tener exactamente 8 caracteres")
        String codigo) {
}
