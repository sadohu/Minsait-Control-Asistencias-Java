package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para operaciones de Justificación
 * SP_PROCESAR_JUSTIFICACION
 *
 * @param p_id_justificacion ID de la justificacion a procesar
 * @param p_id_aprobador     ID del usuario que aprueba/rechaza
 * @param p_username         Username para auditoria
 * @param p_accion           Accion: 'APROBAR' o 'RECHAZAR'
 * @param p_comentario       Comentario del aprobador
 *
 * @param p_estado_nuevo     OUT - Nuevo estado de la justificacion
 * @param p_mensaje          OUT - Mensaje de resultado
 * 
 *                           PROCEDURE sp_procesar_justificacion(
 *                           p_id_justificacion IN NUMBER,
 *                           p_id_aprobador IN NUMBER,
 *                           p_username IN VARCHAR2,
 *                           p_accion IN VARCHAR2,
 *                           p_comentario IN VARCHAR2 DEFAULT NULL,
 *                           p_estado_nuevo OUT VARCHAR2,
 *                           p_mensaje OUT VARCHAR2
 *                           );
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionGestionResponseDto {
    private String estadoNuevo;
    private String mensaje;
}
