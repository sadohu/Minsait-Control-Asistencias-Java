package com.minsait.asistencia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RolResponseDto {
    private Long idRol;
    private String codigo;
    private String nombre;
    private String descripcion;
    private Boolean isEnabled;
}
