package com.smartStamp;

import com.smartStamp.etiquetas.application.TarjetaService;
import com.smartStamp.etiquetas.util.GenerarCodigo;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private GenerarCodigo generarCodigo;

    @Inject
    private TarjetaService tarjetaService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
       System.out.println("[Main] Funciono");

        // 1. Crea o recupera un código pendiente para una orden de prueba
        var codigoObj = generarCodigo.crearCodigo("ORD-PRUEBA-001");
        System.out.println("Código generado: " + codigoObj);

        // 2. Crea una tarjeta de prueba y extrae su UID real
        System.out.println(tarjetaService.crearTarjeta());
        var tarjetas = tarjetaService.listarTarjetas(); 
        String uidPrueba = tarjetas.get(tarjetas.size() - 1).getUID();

        // 3. Prueba acumular (+1 compra y pasa el código a 'usado')
        var dtoAcumulado = tarjetaService.acumular(uidPrueba, codigoObj.getCodigo());
        System.out.println("Después de acumular: " + dtoAcumulado);

        // 4. Prueba repetir el mismo código (debe lanzar WebApplicationException 409)
        try {
            tarjetaService.acumular(uidPrueba, codigoObj.getCodigo());
        } catch (Exception e) {
            System.out.println("Intento duplicado bloqueado correctamente: " + e.getMessage());
        }

        Quarkus.waitForExit();
        return 0;
    }

}
