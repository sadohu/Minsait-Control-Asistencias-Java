package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa la tabla TIPO_JUSTIFICACION
 * Catálogo de tipos de justificación (TARDANZA, AUSENCIA, PERMISO)
 */
@Entity
@Table(name = "TIPO_JUSTIFICACION")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoJustificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tipo_justificacion")
    @SequenceGenerator(name = "seq_tipo_justificacion", sequenceName = "SEQ_TIPO_JUSTIFICACION", allocationSize = 1)
    @Column(name = "id_tipo_justificacion")
    private Long idTipoJustificacion;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "is_enabled")
    private Boolean isEnabled;

}
