package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRow;

@Component
public class HistorialAsistenciaMapper {

        public HistorialAsistenciaResponseDto toDto(List<Object[]> results, Integer totalRegistros) {
                // System.out.println("Total Registros: " + (totalRegistros != null ?
                // totalRegistros : 0));
                // for (Object[] row : results) {
                // System.out.println("Row: ");
                // for (Object col : row) {
                // System.out.print(col + " | ");
                // }
                // System.out.println();
                // }

                // Mapear resultados a DTO
                List<HistorialAsistenciaRow> rows = results.stream().map(
                                record -> HistorialAsistenciaRow.builder()
                                                .idAsistencia(((Number) record[0]).longValue())
                                                .fechaCheckin(record[1] != null ? record[1].toString() : null)
                                                .fechaCheckout(record[2] != null ? record[2].toString() : null)
                                                .esTardanza(record[3] != null ? ((Number) record[3]).intValue() == 1
                                                                : null)
                                                .minutosTardanza(record[4] != null ? ((Number) record[4]).intValue()
                                                                : null)
                                                .observaciones((String) record[5])
                                                .idUsuario(((Number) record[6]).longValue())
                                                .nombres((String) record[7])
                                                .apellidoPaterno((String) record[8])
                                                .apellidoMaterno((String) record[9])
                                                .nombreCompleto((String) record[10])
                                                .idTipoRegistro(((Number) record[11]).longValue())
                                                .tipoRegistroNombre((String) record[12])
                                                // TODO: Cambiar a Minutos trabajados y convertir a String formato HH:mm
                                                .horasTrabajadas(record[13] != null ? ((Number) record[13]).intValue()
                                                                : null)
                                                .build())
                                .toList();
                // Construir y retornar el DTO de respuesta
                return HistorialAsistenciaResponseDto.builder()
                                .registros(rows)
                                .totalRegistros(totalRegistros != null ? totalRegistros : 0)
                                .build();
        }

        public HistorialAsistenciaResponseDto toReporteAsistenciasPeriodoDto(List<Object[]> results,
                        Integer totalEmpleados,
                        Integer totalAsistencias, Integer porcentajePuntualidad) {

                return HistorialAsistenciaResponseDto.builder()
                                .totalEmpleados(totalEmpleados != null ? totalEmpleados : 0)
                                .totalAsistencias(totalAsistencias != null ? totalAsistencias : 0)
                                .porcentajePuntualidad(porcentajePuntualidad != null ? porcentajePuntualidad : 0)
                                .build();
        }
}
