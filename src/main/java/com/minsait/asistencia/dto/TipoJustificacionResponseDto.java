package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para Tipo Justificación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoJustificacionResponseDto {

    private Long idTipoJustificacion;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Boolean isEnabled;
}
