package com.minsait.asistencia.dto.asistencia;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para operaciones de Asistencia
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsistenciaRequestDto {

    private Long idUsuario;
    private Long idTipoRegistro;
    private String fechaCheckin; // Formato: "dd-MM-yyyy HH:mm:ss"
    private String fechaCheckout; // Formato: "dd-MM-yyyy HH:mm:ss"
    private String observaciones;
}
