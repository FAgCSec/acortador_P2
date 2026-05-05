package com.acortador.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CrearEnlaceRequest {
    private String urlOriginal;
    private String urlImagen;
    private String descripcion;
}
