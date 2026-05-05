package com.acortador.domain.ports;

public interface GeneradorEnlacesPort {
    String generar();
    boolean esValido(String enlace);
}
