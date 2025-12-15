package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para Tipo Registro
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoRegistroResponseDto {

    private Long idTipoRegistro;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Boolean isEnabled;
}
