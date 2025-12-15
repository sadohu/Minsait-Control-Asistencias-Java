package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * DTO de solicitud para consultar historial de asistencias
 * 
 * @param fechaInicio Fecha de inicio (opcional) formato: dd/MM/yyyy
 * @param fechaFin    Fecha de fin (opcional) formato: dd/MM/yyyy
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class HistorialAsistenciaRequestDto {
    Long idUsuarioConsulta;
    String fechaInicio;
    String fechaFin;
    Boolean soloTardanzas;
}
