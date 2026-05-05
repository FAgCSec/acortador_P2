package com.acortador.infrastructure.adapters.mongodb;

import com.acortador.domain.model.Metadatos;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "metadatos")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetadatosMongoDocument {
    @Id
    private String id;
    private String enlaceId;
    private String urlImagen;
    private String descripcion;
    private LocalDateTime fechaCreacion;

    public Metadatos toDomain() {
        return Metadatos.builder()
                .id(this.id)
                .enlaceId(this.enlaceId)
                .urlImagen(this.urlImagen)
                .descripcion(this.descripcion)
                .fechaCreacion(this.fechaCreacion)
                .build();
    }

    public static MetadatosMongoDocument fromDomain(Metadatos metadatos) {
        return MetadatosMongoDocument.builder()
                .id(metadatos.getId())
                .enlaceId(metadatos.getEnlaceId())
                .urlImagen(metadatos.getUrlImagen())
                .descripcion(metadatos.getDescripcion())
                .fechaCreacion(metadatos.getFechaCreacion())
                .build();
    }
}
