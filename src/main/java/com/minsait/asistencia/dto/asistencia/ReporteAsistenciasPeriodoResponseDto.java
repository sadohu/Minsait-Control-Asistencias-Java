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
public class ReporteAsistenciasPeriodoResponseDto {

    List<ReporteAsistenciaPeriodoRowDto> registros;
    Integer totalEmpleados; // SP_REPORTE_ASISTENCIAS_PERIODO
    Integer totalAsistencias; // SP_REPORTE_ASISTENCIAS_PERIODO
    Integer porcentajePuntualidad; // SP_REPORTE_ASISTENCIAS_PERIODO
}
