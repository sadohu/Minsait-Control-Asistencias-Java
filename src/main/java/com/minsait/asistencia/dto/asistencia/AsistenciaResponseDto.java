package com.minsait.asistencia.dto.asistencia;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsistenciaResponseDto {

    private Long idAsistencia;
    private Long idUsuario;
    private Long idTipoRegistro;
    private String fechaCheckin;
    private String fechaCheckout;
    private Boolean esTardanza;
    private Integer minutosTardanza;
    private String observaciones;
    private Boolean isEnabled;
    private String createdAt;
    private String createdBy;
    private String updatedAt;
    private String updatedBy;

    AsistenciaResponseDto(
            Long idAsistencia,
            Long idUsuario,
            Long idTipoRegistro,
            LocalDateTime fechaCheckin,
            LocalDateTime fechaCheckout,
            Boolean esTardanza,
            Integer minutosTardanza,
            String observaciones,
            Boolean isEnabled,
            LocalDateTime createdAt,
            String createdBy,
            LocalDateTime updatedAt,
            String updatedBy) {
        this.idAsistencia = idAsistencia;
        this.idUsuario = idUsuario;
        this.idTipoRegistro = idTipoRegistro;
        this.fechaCheckin = fechaCheckin != null ? fechaCheckin.toString() : null;
        this.fechaCheckout = fechaCheckout != null ? fechaCheckout.toString() : null;
        this.esTardanza = esTardanza;
        this.minutosTardanza = minutosTardanza;
        this.observaciones = observaciones;
        this.isEnabled = isEnabled;
        this.createdAt = createdAt != null ? createdAt.toString() : null;
        this.createdBy = createdBy;
        this.updatedAt = updatedAt != null ? updatedAt.toString() : null;
        this.updatedBy = updatedBy;
    }
}
