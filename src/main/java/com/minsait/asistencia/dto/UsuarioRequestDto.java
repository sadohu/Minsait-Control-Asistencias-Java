package com.minsait.asistencia.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequestDto {
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private List<Long> roles;
}
