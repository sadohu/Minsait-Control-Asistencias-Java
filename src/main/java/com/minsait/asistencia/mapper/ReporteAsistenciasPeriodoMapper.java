package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciaPeriodoRowDto;

/**
 * Mapper para el procedimiento SP_REPORTE_ASISTENCIAS_PERIODO
 */
@Component
public class ReporteAsistenciasPeriodoMapper {

    /**
     * Mapea los resultados del procedimiento almacenado a DTO
     * 
     * @param results               Lista de resultados del cursor
     * @param totalEmpleados        Total de empleados en el reporte
     * @param totalAsistencias      Total de asistencias del periodo
     * @param porcentajePuntualidad Porcentaje de puntualidad global
     * @return ReporteAsistenciasPeriodoResponseDto
     */
    public ReporteAsistenciasPeriodoResponseDto toDto(List<Object[]> results,
            Integer totalEmpleados, Integer totalAsistencias, Integer porcentajePuntualidad) {

        // Mapear cada fila del cursor a un DTO
        List<ReporteAsistenciaPeriodoRowDto> rows = results.stream().map(
                record -> ReporteAsistenciaPeriodoRowDto.builder()
                        .idUsuario(((Number) record[0]).longValue())
                        .nombreCompleto((String) record[1])
                        .totalAsistencias(record[2] != null ? ((Number) record[2]).intValue() : 0)
                        .totalTardanzas(record[3] != null ? ((Number) record[3]).intValue() : 0)
                        .totalAusencias(record[4] != null ? ((Number) record[4]).intValue() : 0) // total_puntuales del
                                                                                                 // SP
                        .promedioMinutosTardanza(record[5] != null ? ((Number) record[5]).intValue() : 0)
                        .diasTrabajados(record[6] != null ? ((Number) record[6]).intValue() : 0)
                        .asistenciasAbiertas(record[7] != null ? ((Number) record[7]).intValue() : 0)
                        .build())
                .toList();

        // Construir y retornar el DTO de respuesta
        return ReporteAsistenciasPeriodoResponseDto.builder()
                .registros(rows)
                .totalEmpleados(totalEmpleados != null ? totalEmpleados : 0)
                .totalAsistencias(totalAsistencias != null ? totalAsistencias : 0)
                .porcentajePuntualidad(porcentajePuntualidad != null ? porcentajePuntualidad : 0)
                .build();
    }
}
