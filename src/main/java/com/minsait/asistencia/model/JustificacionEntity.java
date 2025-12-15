package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla JUSTIFICACION
 * Gestión de justificaciones con workflow de aprobación
 */
@Entity
@Table(name = "JUSTIFICACION")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_justificacion")
    @SequenceGenerator(name = "seq_justificacion", sequenceName = "SEQ_JUSTIFICACION", allocationSize = 1)
    @Column(name = "id_justificacion")
    private Long idJustificacion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_asistencia")
    private AsistenciaEntity asistencia;

    @ManyToOne
    @JoinColumn(name = "id_tipo_justificacion")
    private TipoJustificacionEntity tipoJustificacion;

    @ManyToOne
    @JoinColumn(name = "id_estado_justificacion")
    private EstadoJustificacionEntity estadoJustificacion;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "fecha_solicitud")
    private LocalDateTime fechaSolicitud;

    @ManyToOne
    @JoinColumn(name = "id_aprobador")
    private UsuarioEntity aprobador;

    @Column(name = "fecha_aprobacion")
    private LocalDateTime fechaAprobacion;

    @Column(name = "comentario_aprobador")
    private String comentarioAprobador;

    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by")
    private String updatedBy;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

}
