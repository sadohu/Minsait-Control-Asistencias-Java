package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.TipoJustificacionRequestDto;
import com.minsait.asistencia.dto.TipoJustificacionResponseDto;
import com.minsait.asistencia.model.TipoJustificacionEntity;

@Component
public class TipoJustificacionMapper {
    // private static final DateTimeFormatter FORMATTER =
    // DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public TipoJustificacionEntity toEntity(TipoJustificacionRequestDto dto) {
        return TipoJustificacionEntity.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public TipoJustificacionResponseDto toDto(TipoJustificacionEntity entity) {
        return TipoJustificacionResponseDto.builder()
                .idTipoJustificacion(entity.getIdTipoJustificacion())
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .isEnabled(entity.getIsEnabled())
                .build();
    }

    public List<TipoJustificacionEntity> toEntityList(List<TipoJustificacionRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }

    public List<TipoJustificacionResponseDto> toDtoList(List<TipoJustificacionEntity> entityList) {
        return entityList.stream()
                .map(this::toDto)
                .toList();
    }
}
