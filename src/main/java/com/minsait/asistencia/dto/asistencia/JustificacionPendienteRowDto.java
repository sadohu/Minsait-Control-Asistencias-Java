package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para una fila de justificación pendiente
 * SP_CONSULTAR_JUSTIFICACIONES_PENDIENTES
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JustificacionPendienteRowDto {

    // Datos de la justificación
    private Long idJustificacion;
    private String motivo;
    private String fechaSolicitud;

    // Datos del empleado solicitante
    private Long idUsuario;
    private String empleadoNombre;

    // Tipo de justificación
    private String tipoJustificacionCodigo;
    private String tipoJustificacionNombre;

    // Datos de la asistencia relacionada
    private Long idAsistencia;
    private String fechaCheckin;
    private Integer esTardanza;
    private Integer minutosTardanza;

    // Días que lleva pendiente
    private Integer diasPendiente;
}
