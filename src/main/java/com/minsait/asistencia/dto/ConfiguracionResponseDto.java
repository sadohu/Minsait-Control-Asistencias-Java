package com.minsait.asistencia.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConfiguracionResponseDto {
    private Long idConfiguracion;
    private String modulo;
    private String codigo;
    private String valor;
    private String tipo_dato;
    private String descripcion;
    private Integer orden;
    private Boolean isEnabled;
    private String updatedAt; // Formato: "dd-MM-yyyy HH:mm:ss"
    private String updatedBy;

    ConfiguracionResponseDto(
            Long idConfiguracion,
            String modulo,
            String codigo,
            String valor,
            String tipo_dato,
            String descripcion,
            Integer orden,
            Boolean isEnabled,
            LocalDateTime updatedAt,
            String updatedBy) {
        this.idConfiguracion = idConfiguracion;
        this.modulo = modulo;
        this.codigo = codigo;
        this.valor = valor;
        this.tipo_dato = tipo_dato;
        this.descripcion = descripcion;
        this.orden = orden;
        this.isEnabled = isEnabled;
        this.updatedAt = updatedAt != null ? updatedAt.toString() : null;
        this.updatedBy = updatedBy;
    }
}
