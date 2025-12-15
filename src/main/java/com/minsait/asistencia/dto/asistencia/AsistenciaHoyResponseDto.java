package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AsistenciaHoyResponseDto {
    Boolean tieneAsistencia;
    Boolean marcarDisponible;
    String tipoMarcacion;
    AsistenciaResponseDto asistencia;
}
