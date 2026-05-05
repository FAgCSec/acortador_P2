package com.acortador.infrastructure.adapters.mysql;

import com.acortador.domain.model.Enlace;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "enlaces")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnlaceJpaEntity {
    @Id
    private String id;

    @Column(nullable = false, unique = true, length = 2048)
    private String urlOriginal;

    @Column(nullable = false, unique = true, length = 100)
    private String urlAcortada;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false)
    private int numeroAccesos;

    public Enlace toDomain() {
        return Enlace.builder()
                .id(this.id)
                .urlOriginal(this.urlOriginal)
                .urlAcortada(this.urlAcortada)
                .fechaCreacion(this.fechaCreacion)
                .numeroAccesos(this.numeroAccesos)
                .build();
    }

    public static EnlaceJpaEntity fromDomain(Enlace enlace) {
        return EnlaceJpaEntity.builder()
                .id(enlace.getId())
                .urlOriginal(enlace.getUrlOriginal())
                .urlAcortada(enlace.getUrlAcortada())
                .fechaCreacion(enlace.getFechaCreacion())
                .numeroAccesos(enlace.getNumeroAccesos())
                .build();
    }
}
