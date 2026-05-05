package com.acortador.infrastructure.ports;

import com.acortador.application.dto.CrearEnlaceRequest;
import com.acortador.application.dto.EnlaceResponse;
import com.acortador.application.usecase.CrearEnlaceUseCase;
import com.acortador.application.usecase.ObtenerTodosEnlacesUseCase;
import com.acortador.application.usecase.RedirigirsePorEnlaceUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/enlaces")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class EnlaceRestController {
    private final CrearEnlaceUseCase crearEnlaceUseCase;
    private final RedirigirsePorEnlaceUseCase redirigirsePorEnlaceUseCase;
    private final ObtenerTodosEnlacesUseCase obtenerTodosEnlacesUseCase;

    @PostMapping
    public ResponseEntity<EnlaceResponse> crearEnlace(@RequestBody CrearEnlaceRequest request) {
        log.info("Solicitud para crear enlace recibida");
        try {
            EnlaceResponse response = crearEnlaceUseCase.ejecutar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            log.error("Error al crear enlace", e);
            throw e;
        }
    }

    @GetMapping
    public ResponseEntity<List<EnlaceResponse>> obtenerTodos() {
        log.info("Solicitud para obtener todos los enlaces");
        List<EnlaceResponse> enlaces = obtenerTodosEnlacesUseCase.ejecutar();
        return ResponseEntity.ok(enlaces);
    }

    @GetMapping("/{urlAcortada}/detalles")
    public ResponseEntity<EnlaceResponse> obtenerDetalles(@PathVariable String urlAcortada) {
        log.info("Solicitud para obtener detalles del enlace: {}", urlAcortada);
        EnlaceResponse response = redirigirsePorEnlaceUseCase.obtenerDetalles(urlAcortada);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{urlAcortada}/redirect")
    public ResponseEntity<Void> redirigir(@PathVariable String urlAcortada) {
        log.info("Solicitud de redirección para: {}", urlAcortada);
        String urlOriginal = redirigirsePorEnlaceUseCase.obtenerUrlOriginal(urlAcortada);
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                .location(URI.create(urlOriginal))
                .build();
    }
}
