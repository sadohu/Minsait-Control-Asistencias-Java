package com.minsait.asistencia.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para Justificación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionResponseDto {

    private Long idJustificacion;
    private Long idSolicitante; // Usuario quien solicita
    private String solicitante;
    private Long idAsistencia;
    private Long idTipoJustificacion;
    private String tipo;
    private Long idEstadoJustificacion;
    private String estado;
    private String motivo;
    private String fechaSolicitud; // Formato: "dd-MM-yyyy HH:mm:ss"
    private Long idAprobador; // Usuario administrador
    private String aprobador;
    private String fechaAprobacion;
    private String comentarioAprobador;
    private Boolean isEnabled;
    private String createdAt;
    private String createdBy;
    private String updatedAt;
    private String updatedBy;

    public JustificacionResponseDto(
            Long idJustificacion,
            Long idSolicitante,
            String solicitante,
            Long idAsistencia,
            Long idTipoJustificacion,
            String tipo,
            Long idEstadoJustificacion,
            String estado,
            String motivo,
            LocalDateTime fechaSolicitud,
            Long idAprobador,
            String aprobador,
            LocalDateTime fechaAprobacion,
            String comentarioAprobador,
            Boolean isEnabled,
            LocalDateTime createdAt,
            String createdBy,
            LocalDateTime updatedAt,
            String updatedBy) {
        this.idJustificacion = idJustificacion;
        this.idSolicitante = idSolicitante;
        this.solicitante = solicitante;
        this.idAsistencia = idAsistencia;
        this.idTipoJustificacion = idTipoJustificacion;
        this.tipo = tipo;
        this.idEstadoJustificacion = idEstadoJustificacion;
        this.estado = estado;
        this.motivo = motivo;
        this.fechaSolicitud = fechaSolicitud != null ? fechaSolicitud.toString() : null;
        this.idAprobador = idAprobador;
        this.aprobador = aprobador;
        this.fechaAprobacion = fechaAprobacion != null ? fechaAprobacion.toString() : null;
        this.comentarioAprobador = comentarioAprobador;
        this.isEnabled = isEnabled;
        this.createdAt = createdAt != null ? createdAt.toString() : null;
        this.createdBy = createdBy;
        this.updatedAt = updatedAt != null ? updatedAt.toString() : null;
        this.updatedBy = updatedBy;
    }
}
