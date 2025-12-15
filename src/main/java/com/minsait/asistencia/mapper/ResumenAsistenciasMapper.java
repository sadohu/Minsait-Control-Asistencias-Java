package com.minsait.asistencia.mapper;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasResponseDto;

/**
 * Mapper para el procedimiento SP_OBTENER_RESUMEN_ASISTENCIAS
 */
@Component
public class ResumenAsistenciasMapper {

    /**
     * Mapea los resultados del procedimiento almacenado a DTO
     * 
     * @param totalDias       Total de días con asistencia
     * @param totalTardanzas  Total de tardanzas
     * @param promedioMinutos Promedio de minutos de tardanza
     * @return ResumenAsistenciasResponseDto
     */
    public ResumenAsistenciasResponseDto toDto(Integer totalDias, Integer totalTardanzas,
            Integer promedioMinutos) {
        return ResumenAsistenciasResponseDto.builder()
                .totalDias(totalDias != null ? totalDias : 0)
                .totalTardanzas(totalTardanzas != null ? totalTardanzas : 0)
                .promedioMinutosTardanza(promedioMinutos != null ? promedioMinutos : 0)
                .build();
    }
}
