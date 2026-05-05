package com.acortador.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnlaceResponse {
    private String id;
    private String urlOriginal;
    private String urlAcortada;
    private String urlImagen;
    private String descripcion;
    private int numeroAccesos;
}
