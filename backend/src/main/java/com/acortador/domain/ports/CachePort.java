package com.acortador.domain.ports;

import java.util.Optional;

public interface CachePort {
    void guardar(String clave, String valor);
    Optional<String> obtener(String clave);
    void eliminar(String clave);
    boolean existe(String clave);
}
