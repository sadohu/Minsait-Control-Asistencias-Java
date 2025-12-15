package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para operaciones de Tipo Justificación
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoJustificacionRequestDto {

    private String codigo;
    private String nombre;
    private String descripcion;
}
