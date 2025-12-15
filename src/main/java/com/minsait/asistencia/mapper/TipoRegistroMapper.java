package com.minsait.asistencia.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.TipoRegistroRequestDto;
import com.minsait.asistencia.dto.TipoRegistroResponseDto;
import com.minsait.asistencia.model.TipoRegistroEntity;

@Component
public class TipoRegistroMapper {
    // private static final DateTimeFormatter FORMATTER =
    // DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public TipoRegistroEntity toEntity(TipoRegistroRequestDto dto) {
        return TipoRegistroEntity.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    public TipoRegistroResponseDto toDto(TipoRegistroEntity entity) {
        return TipoRegistroResponseDto.builder()
                .idTipoRegistro(entity.getIdTipoRegistro())
                .codigo(entity.getCodigo())
                .nombre(entity.getNombre())
                .descripcion(entity.getDescripcion())
                .isEnabled(entity.getIsEnabled())
                .build();
    }

    public List<TipoRegistroEntity> toEntityList(List<TipoRegistroRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }

    public List<TipoRegistroResponseDto> toDtoList(List<TipoRegistroEntity> entityList) {
        return entityList.stream()
                .map(this::toDto)
                .toList();
    }
}
