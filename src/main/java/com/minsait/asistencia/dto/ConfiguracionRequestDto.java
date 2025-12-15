package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConfiguracionRequestDto {
    private String modulo;
    private String codigo;
    private String valor;
    private String tipo_dato;
    private String descripcion;
}
