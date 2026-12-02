package com.smartStamp.etiquetas.resources;

import com.smartStamp.etiquetas.application.AuditoriaRegistroService;
import com.smartStamp.etiquetas.dto.RegistroDto;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

//@Path ("/api/registro")
//@Produces (MediaType.APPLICATION_JSON)
public class RegistroResouce {

    @Inject 
    private AuditoriaRegistroService auditoriaRegistroService;




}
