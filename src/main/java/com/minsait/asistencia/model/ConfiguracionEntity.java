package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla CONFIGURACION
 * Parámetros de configuración del sistema
 */
@Entity
@Table(name = "CONFIGURACION")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConfiguracionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_configuracion")
    @SequenceGenerator(name = "seq_configuracion", sequenceName = "SEQ_CONFIGURACION", allocationSize = 1)
    @Column(name = "id_configuracion")
    private Long idConfiguracion;

    @Column(name = "modulo")
    private String modulo;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "valor")
    private String valor;

    @Column(name = "tipo_dato")
    private String tipo_dato;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "orden")
    private Integer orden;

    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by")
    private String updatedBy;

    @PrePersist
    protected void onCreate() {
        this.updatedAt = LocalDateTime.now();
    }
}
