package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para consultar resumen de asistencias
 * SP_OBTENER_RESUMEN_ASISTENCIAS
 * 
 * @param fechaInicio Fecha de inicio del periodo (opcional) formato: dd/MM/yyyy
 * @param fechaFin    Fecha de fin del periodo (opcional) formato: dd/MM/yyyy
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumenAsistenciasRequestDto {
    private Long idUsuarioConsulta;
    private String fechaInicio;
    private String fechaFin;
}
