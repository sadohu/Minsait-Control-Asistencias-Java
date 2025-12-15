package com.minsait.asistencia.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.minsait.asistencia.model.RolEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDto {
    private Long idUsuario;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String username;
    private List<RolEntity> roles;
    private Integer authAttempts;
    private String fechaBloqueo;
    private Boolean isEnabled;
    private String createdAt;
    private String createdBy;
    private String updatedAt;
    private String updatedBy;

    UsuarioResponseDto(
            Long idUsuario,
            String nombres,
            String apellidoPaterno,
            String apellidoMaterno,
            String username,
            List<RolEntity> roles,
            Integer authAttempts,
            LocalDateTime fechaBloqueo,
            Boolean isEnabled,
            LocalDateTime createdAt,
            String createdBy,
            LocalDateTime updatedAt,
            String updatedBy) {
        this.idUsuario = idUsuario;
        this.nombres = nombres;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.username = username;
        this.roles = roles;
        this.authAttempts = authAttempts;
        this.fechaBloqueo = fechaBloqueo != null ? fechaBloqueo.toString() : null;
        this.isEnabled = isEnabled;
        this.createdAt = createdAt != null ? createdAt.toString() : null;
        this.createdBy = createdBy;
        this.updatedAt = updatedAt != null ? updatedAt.toString() : null;
        this.updatedBy = updatedBy;
    }
}
