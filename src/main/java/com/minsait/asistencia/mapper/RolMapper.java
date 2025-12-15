package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.RolRequestDto;
import com.minsait.asistencia.dto.RolResponseDto;
import com.minsait.asistencia.model.RolEntity;

@Component
public class RolMapper {

    public RolEntity toEntity(RolRequestDto dto) {
        return RolEntity.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .isEnabled(true)
                .build();
    }

    public RolResponseDto toDto(RolEntity entity) {
        return RolResponseDto.builder()
                .idRol(entity.getIdRol())
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .isEnabled(entity.getIsEnabled())
                .build();
    }

    public List<RolEntity> toEntityList(List<RolRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }

    public List<RolResponseDto> toDtoList(List<RolEntity> entities) {
        return entities.stream()
                .map(this::toDto)
                .toList();
    }
}
