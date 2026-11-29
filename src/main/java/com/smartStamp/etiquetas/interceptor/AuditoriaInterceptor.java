package com.smartStamp.etiquetas.interceptor;

import com.smartStamp.etiquetas.application.AuditoriaService;
import com.smartStamp.etiquetas.dto.DescuentoRequest;
import com.smartStamp.etiquetas.dto.TarjetaDto;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@Auditoria 
@Priority (Interceptor.Priority.APPLICATION)
public class AuditoriaInterceptor {

    @Inject 
    AuditoriaService auditoriaService;

    @AroundInvoke 
    public Object auditar(InvocationContext context) throws Exception{

        Object[] params = context.getParameters();
        String tagId = (params != null && params.length > 0 && params[0] instanceof String s) ? s : null;
        int cantidad = (params != null && params.length > 1 && params[1] instanceof DescuentoRequest req) ? req.cantidad() : 0;
        
        try{
            Object resultado = context.proceed();

            Integer saldoRestante = (resultado instanceof TarjetaDto dto) ? dto.comprasAcumuladas() : null;
            auditoriaService.registrar(tagId, cantidad, true, saldoRestante, "Descuento aplicado exitosamente");
            return resultado;
        } catch (Exception e){
            String detalle = e.getMessage() != null && !e.getMessage().isBlank()
                    ? e.getMessage()
                    : e.getClass().getSimpleName();
            auditoriaService.registrar(tagId, cantidad, false, null, detalle);
            throw e;
        }
    }
}
