package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa la tabla TIPO_REGISTRO
 * Catálogo de tipos de registro (BOTON, QR)
 */
@Entity
@Table(name = "TIPO_REGISTRO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoRegistroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tipo_registro")
    @SequenceGenerator(name = "seq_tipo_registro", sequenceName = "SEQ_TIPO_REGISTRO", allocationSize = 1)
    @Column(name = "id_tipo_registro")
    private Long idTipoRegistro;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "is_enabled")
    private Boolean isEnabled;
}
