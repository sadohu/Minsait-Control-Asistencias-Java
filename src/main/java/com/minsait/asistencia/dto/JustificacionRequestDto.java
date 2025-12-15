package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para operaciones de Justificación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionRequestDto {

    private Long idSolicitante;
    private Long idAsistencia;
    private Long idTipoJustificacion;
    private Long idEstadoJustificacion;
    private String motivo;
    private Long idAprobador;
    private String comentarioAprobador;
}
