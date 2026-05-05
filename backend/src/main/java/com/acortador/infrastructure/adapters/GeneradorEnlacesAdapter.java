package com.acortador.infrastructure.adapters;

import com.acortador.domain.ports.GeneradorEnlacesPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Random;

@Component
@Slf4j
public class GeneradorEnlacesAdapter implements GeneradorEnlacesPort {
    private static final String CARACTERES = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int LONGITUD_ENLACE = 6;
    private final Random random = new Random();

    @Override
    public String generar() {
        StringBuilder enlace = new StringBuilder();
        for (int i = 0; i < LONGITUD_ENLACE; i++) {
            enlace.append(CARACTERES.charAt(random.nextInt(CARACTERES.length())));
        }
        log.debug("Enlace generado: {}", enlace);
        return enlace.toString();
    }

    @Override
    public boolean esValido(String enlace) {
        return enlace != null && enlace.length() == LONGITUD_ENLACE && 
               enlace.matches("[a-zA-Z0-9]+");
    }
}
