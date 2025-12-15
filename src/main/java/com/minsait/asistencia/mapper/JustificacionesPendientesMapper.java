package com.minsait.asistencia.mapper;

import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.asistencia.JustificacionPendienteRowDto;
import com.minsait.asistencia.dto.asistencia.JustificacionesPendientesResponseDto;

/**
 * Mapper para el procedimiento SP_CONSULTAR_JUSTIFICACIONES_PENDIENTES
 */
@Component
public class JustificacionesPendientesMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /**
     * Mapea los resultados del procedimiento almacenado a DTO
     * 
     * @param results         Lista de resultados del cursor
     * @param totalPendientes Total de justificaciones pendientes
     * @return JustificacionesPendientesResponseDto
     */
    public JustificacionesPendientesResponseDto toDto(List<Object[]> results, Integer totalPendientes) {

        // Mapear cada fila del cursor a un DTO
        List<JustificacionPendienteRowDto> rows = results.stream().map(
                record -> {
                    // Convertir Timestamp a String formateado
                    // Estructura del cursor:
                    // 0: id_justificacion, 1: motivo, 2: fecha_solicitud, 3: id_usuario,
                    // 4: empleado_nombre, 5: tipo_codigo, 6: tipo_nombre, 7: id_asistencia,
                    // 8: fecha_checkin, 9: es_tardanza, 10: minutos_tardanza, 11: dias_pendiente

                    Timestamp fechaSolicitud = (Timestamp) record[2];
                    Timestamp fechaCheckin = (Timestamp) record[8];

                    return JustificacionPendienteRowDto.builder()
                            // Datos de la justificación
                            .idJustificacion(((Number) record[0]).longValue())
                            .motivo((String) record[1])
                            .fechaSolicitud(
                                    fechaSolicitud != null ? fechaSolicitud.toLocalDateTime().format(FORMATTER) : null)

                            // Datos del empleado solicitante
                            .idUsuario(((Number) record[3]).longValue())
                            .empleadoNombre((String) record[4])

                            // Tipo de justificación
                            .tipoJustificacionCodigo((String) record[5])
                            .tipoJustificacionNombre((String) record[6])

                            // Datos de la asistencia relacionada
                            .idAsistencia(((Number) record[7]).longValue())
                            .fechaCheckin(
                                    fechaCheckin != null ? fechaCheckin.toLocalDateTime().format(FORMATTER) : null)
                            .esTardanza(record[9] != null ? ((Number) record[9]).intValue() : null)
                            .minutosTardanza(record[10] != null ? ((Number) record[10]).intValue() : null)

                            // Días que lleva pendiente
                            .diasPendiente(record[11] != null ? ((Number) record[11]).intValue() : null)
                            .build();
                }).toList();

        // Construir y retornar el DTO de respuesta
        return JustificacionesPendientesResponseDto.builder()
                .registros(rows)
                .totalPendientes(totalPendientes != null ? totalPendientes : 0)
                .build();
    }
}
