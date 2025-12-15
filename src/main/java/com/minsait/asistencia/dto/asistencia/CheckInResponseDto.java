package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckInResponseDto {
    private Long idAsistencia;
    private Boolean esTardanza;
    private String tiempoTardanza;
    private String mensaje;
    private String fecha;
}
