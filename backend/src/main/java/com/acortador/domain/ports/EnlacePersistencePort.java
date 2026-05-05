package com.acortador.domain.ports;

import com.acortador.domain.model.Enlace;
import java.util.Optional;
import java.util.List;

public interface EnlacePersistencePort {
    Enlace guardar(Enlace enlace);
    Optional<Enlace> obtenerPorId(String id);
    Optional<Enlace> obtenerPorUrlAcortada(String urlAcortada);
    Optional<Enlace> obtenerPorUrlOriginal(String urlOriginal);
    List<Enlace> obtenerTodos();
    Enlace actualizar(Enlace enlace);
    void eliminar(String id);
}
