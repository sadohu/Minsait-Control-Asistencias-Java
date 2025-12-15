package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumenAsistenciasResponseDto {

    Integer totalDias; // SP_OBTENER_RESUMEN_ASISTENCIAS
    Integer totalTardanzas; // SP_OBTENER_RESUMEN_ASISTENCIAS
    Integer promedioMinutosTardanza; // SP_OBTENER_RESUMEN_ASISTENCIAS
}
