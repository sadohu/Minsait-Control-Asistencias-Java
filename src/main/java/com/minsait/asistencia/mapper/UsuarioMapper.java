package com.minsait.asistencia.mapper;

import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.UsuarioRequestDto;
import com.minsait.asistencia.dto.UsuarioResponseDto;
import com.minsait.asistencia.model.UsuarioEntity;

@Component
public class UsuarioMapper {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public UsuarioEntity toEntity(UsuarioRequestDto dto) {
        return UsuarioEntity.builder()
                .nombres(dto.getNombres())
                .apellidoPaterno(dto.getApellidoPaterno())
                .apellidoMaterno(dto.getApellidoMaterno())
                .build();
    }

    public UsuarioResponseDto toDto(UsuarioEntity entity) {
        return UsuarioResponseDto.builder()
                .idUsuario(entity.getIdUsuario())
                .nombres(entity.getNombres())
                .apellidoPaterno(entity.getApellidoPaterno())
                .apellidoMaterno(entity.getApellidoMaterno())
                .username(entity.getUsername())
                .authAttempts(entity.getAuthAttempts())
                .fechaBloqueo(entity.getFechaBloqueo() != null ? entity.getFechaBloqueo().format(FORMATTER) : null)
                .isEnabled(entity.getIsEnabled())
                .createdAt(entity.getCreatedAt() != null ? entity.getCreatedAt().format(FORMATTER) : null)
                .createdBy(entity.getCreatedBy())
                .updatedAt(entity.getUpdatedAt() != null ? entity.getUpdatedAt().format(FORMATTER) : null)
                .updatedBy(entity.getUpdatedBy())
                .build();
    }

    public List<UsuarioEntity> toEntityList(List<UsuarioRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }

    public List<UsuarioResponseDto> toDtoList(List<UsuarioEntity> entities) {
        return entities.stream()
                .map(this::toDto)
                .toList();
    }

}
