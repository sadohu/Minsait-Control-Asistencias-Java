package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para operaciones de Justificación
 * SP_SOLICITAR_JUSTIFICACION
 *
 * @param p_id_usuario         ID del usuario solicitante
 * @param p_username           Username para auditoria
 * @param p_id_asistencia      ID de la asistencia a justificar
 * @param p_tipo_justificacion Codigo del tipo (TARDANZA, AUSENCIA, PERMISO)
 * @param p_motivo             Motivo de la justificacion
 *
 * @param p_id_justificacion   OUT - ID de la justificacion creada
 * @param p_mensaje            OUT - Mensaje de resultado
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionSolicitudRequestDto {
    private Long idAsistencia;
    private Long idTipoJustificacion;
    private String motivo;
}
