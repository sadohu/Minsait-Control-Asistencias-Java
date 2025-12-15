package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckOutResponseDto {
    private Long idAsistencia;
    private Integer horasTrabajadas;
    private String mensaje;
    private String fecha;
}
