package com.acortador.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Metadatos {
    private String id;
    private String enlaceId;
    private String urlImagen;
    private String descripcion;
    private LocalDateTime fechaCreacion;
}
