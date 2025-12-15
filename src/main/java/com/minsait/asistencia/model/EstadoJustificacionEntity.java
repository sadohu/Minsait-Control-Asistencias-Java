package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa la tabla ESTADO_JUSTIFICACION
 * Catálogo de estados de justificación (PENDIENTE, APROBADO, RECHAZADO)
 */
@Entity
@Table(name = "ESTADO_JUSTIFICACION")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstadoJustificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estado_justificacion")
    @SequenceGenerator(name = "seq_estado_justificacion", sequenceName = "SEQ_ESTADO_JUSTIFICACION", allocationSize = 1)
    @Column(name = "id_estado_justificacion")
    private Long idEstadoJustificacion;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "orden")
    private Integer orden;

    @Column(name = "is_enabled")
    private Boolean isEnabled;

}
