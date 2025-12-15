package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Fila del historial de asistencias
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistorialAsistenciaRow {
    /*
     *
     * SELECT
     * a.id_asistencia,
     * a.fecha_checkin,
     * a.fecha_checkout,
     * a.es_tardanza,
     * a.minutos_tardanza,
     * a.observaciones,
     * 
     * 
     * u.id_usuario,
     * u.nombres,
     * u.apellido_paterno,
     * u.apellido_materno,
     * u.nombres || ' ' || u.apellido_paterno || ' ' ||
     * NVL(u.apellido_materno, '') AS nombre_completo,
     * 
     * tr.id_tipo_registro,
     * tr.nombre AS tipo_registro_nombre,
     * 
     * 
     * CASE
     * WHEN a.fecha_checkout IS NOT NULL THEN
     * ROUND((CAST(a.fecha_checkout AS DATE) -
     * CAST(a.fecha_checkin AS DATE)) * 24, 2)
     * ELSE NULL
     * END AS horas_trabajadas
     * 
     * FROM ASISTENCIA a
     */
    private Long idAsistencia;
    private String fechaCheckin;
    private String fechaCheckout;
    private Boolean esTardanza;
    private Integer minutosTardanza;
    private String observaciones;
    private Long idUsuario;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCompleto;
    private Long idTipoRegistro;
    private String tipoRegistroNombre;
    private Integer horasTrabajadas;

}
