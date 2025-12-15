package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReporteAsistenciaPeriodoRowDto {
    private Long idUsuario;
    private String nombreCompleto;
    private Integer totalAsistencias;
    private Integer totalTardanzas;
    private Integer totalAusencias;
    private Integer promedioMinutosTardanza;
    private Integer diasTrabajados;
    private Integer asistenciasAbiertas;
}
