package com.acortador.infrastructure.exception;

import com.acortador.domain.exception.DatosInvalidosException;
import com.acortador.domain.exception.DomainException;
import com.acortador.domain.exception.EnlaceNoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(EnlaceNoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> manejarEnlaceNoEncontrado(EnlaceNoEncontradoException ex) {
        log.warn("Enlace no encontrado: {}", ex.getMessage());
        Map<String, Object> body = construirErrorResponse("Enlace no encontrado", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(DatosInvalidosException.class)
    public ResponseEntity<Map<String, Object>> manejarDatosInvalidos(DatosInvalidosException ex) {
        log.warn("Datos inválidos: {}", ex.getMessage());
        Map<String, Object> body = construirErrorResponse("Datos inválidos", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Map<String, Object>> manejarDomainException(DomainException ex) {
        log.error("Error de dominio: {}", ex.getMessage());
        Map<String, Object> body = construirErrorResponse("Error de dominio", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarExcepcionGeneral(Exception ex) {
        log.error("Error inesperado", ex);
        Map<String, Object> body = construirErrorResponse("Error interno del servidor", "Ocurrió un error inesperado");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private Map<String, Object> construirErrorResponse(String error, String mensaje) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("error", error);
        body.put("mensaje", mensaje);
        return body;
    }
}
