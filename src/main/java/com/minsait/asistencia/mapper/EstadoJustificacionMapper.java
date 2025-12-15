package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.EstadoJustificacionRequestDto;
import com.minsait.asistencia.dto.EstadoJustificacionResponseDto;
import com.minsait.asistencia.model.EstadoJustificacionEntity;

@Component
public class EstadoJustificacionMapper {
    // private static final DateTimeFormatter FORMATTER =
    // DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public EstadoJustificacionEntity toEntity(EstadoJustificacionRequestDto dto) {
        return EstadoJustificacionEntity.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public EstadoJustificacionResponseDto toDto(EstadoJustificacionEntity entity) {
        return EstadoJustificacionResponseDto.builder()
                .idEstadoJustificacion(entity.getIdEstadoJustificacion())
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .orden(entity.getOrden())
                .isEnabled(entity.getIsEnabled())
                .build();
    }

    public List<EstadoJustificacionEntity> toEntityList(List<EstadoJustificacionRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }

    public List<EstadoJustificacionResponseDto> toDtoList(List<EstadoJustificacionEntity> entityList) {
        return entityList.stream()
                .map(this::toDto)
                .toList();
    }
}
