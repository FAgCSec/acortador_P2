package com.acortador.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Enlace {
    private String id;
    private String urlOriginal;
    private String urlAcortada;
    private LocalDateTime fechaCreacion;
    private int numeroAccesos;
}
