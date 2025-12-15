package com.minsait.asistencia.dto.asistencia;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistorialAsistenciaResponseDto {

    List<HistorialAsistenciaRow> registros;
    Integer totalRegistros; // SP_CONSULTAR_HISTORIAL_ASISTENCIAS

    Integer totalDias; // SP_OBTENER_RESUMEN_ASISTENCIAS
    Integer totalTardanzas; // SP_OBTENER_RESUMEN_ASISTENCIAS
    Integer promedioMinutosTardanza; // SP_OBTENER_RESUMEN_ASISTENCIAS

    Integer totalEmpleados; // SP_REPORTE_ASISTENCIAS_PERIODO
    Integer totalAsistencias; // SP_REPORTE_ASISTENCIAS_PERIODO
    Integer porcentajePuntualidad; // SP_REPORTE_ASISTENCIAS_PERIODO

    Integer totalPendientes; // SP_CONSULTAR_JUSTIFICACIONES_PENDIENTES

}
