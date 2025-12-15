package com.minsait.asistencia.dto.asistencia;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para generar reporte de asistencias por periodo
 * SP_REPORTE_ASISTENCIAS_PERIODO
 * 
 * @param fechaInicio Fecha de inicio del periodo (requerido) formato:
 *                    dd/MM/yyyy
 * @param fechaFin    Fecha de fin del periodo (requerido) formato: dd/MM/yyyy
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReporteAsistenciasPeriodoRequestDto {

    @NotNull(message = "La fecha de inicio es requerida")
    private String fechaInicio;

    @NotNull(message = "La fecha de fin es requerida")
    private String fechaFin;
}
