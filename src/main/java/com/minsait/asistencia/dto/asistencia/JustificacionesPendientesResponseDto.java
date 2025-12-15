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
public class JustificacionesPendientesResponseDto {

    List<JustificacionPendienteRowDto> registros;
    Integer totalPendientes; // SP_CONSULTAR_JUSTIFICACIONES_PENDIENTES
}
