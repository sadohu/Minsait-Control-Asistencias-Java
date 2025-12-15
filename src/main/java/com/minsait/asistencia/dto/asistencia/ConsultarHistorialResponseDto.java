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
public class ConsultarHistorialResponseDto {

    List<HistorialAsistenciaRow> registros;
    Integer totalRegistros; // SP_CONSULTAR_HISTORIAL_ASISTENCIAS
}
