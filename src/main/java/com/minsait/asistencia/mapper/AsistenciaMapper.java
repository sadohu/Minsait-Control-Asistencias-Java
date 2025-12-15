package com.minsait.asistencia.mapper;

import com.minsait.asistencia.dto.asistencia.AsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.AsistenciaResponseDto;
import com.minsait.asistencia.model.AsistenciaEntity;
import com.minsait.asistencia.model.TipoRegistroEntity;
import com.minsait.asistencia.model.UsuarioEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Mapper para convertir entre AsistenciaEntity y DTOs
 */
@Component
public class AsistenciaMapper {

        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        public AsistenciaEntity toEntity(AsistenciaRequestDto dto) {
                return AsistenciaEntity.builder()
                                .usuario(dto.getIdUsuario() != null
                                                ? UsuarioEntity.builder().idUsuario(dto.getIdUsuario()).build()
                                                : null)
                                .tipoRegistro(dto.getIdTipoRegistro() != null
                                                ? TipoRegistroEntity.builder().idTipoRegistro(dto.getIdTipoRegistro())
                                                                .build()
                                                : null)
                                .fechaCheckin(dto.getFechaCheckin() != null && !dto.getFechaCheckin().isEmpty()
                                                ? LocalDateTime.parse(dto.getFechaCheckin(), FORMATTER)
                                                : null)
                                .fechaCheckout(dto.getFechaCheckout() != null && !dto.getFechaCheckout().isEmpty()
                                                ? LocalDateTime.parse(dto.getFechaCheckout(), FORMATTER)
                                                : null)
                                .observaciones(dto.getObservaciones())
                                .build();
        }

        public AsistenciaResponseDto toDto(AsistenciaEntity entity) {
                return AsistenciaResponseDto.builder()
                                .idAsistencia(entity.getIdAsistencia())
                                .idUsuario(entity.getUsuario() != null
                                                ? entity.getUsuario().getIdUsuario()
                                                : null)
                                .idTipoRegistro(entity.getTipoRegistro() != null
                                                ? entity.getTipoRegistro().getIdTipoRegistro()
                                                : null)
                                .fechaCheckin(entity.getFechaCheckin() != null
                                                ? entity.getFechaCheckin().format(FORMATTER)
                                                : null)
                                .fechaCheckout(entity.getFechaCheckout() != null
                                                ? entity.getFechaCheckout().format(FORMATTER)
                                                : null)
                                .esTardanza(entity.getEsTardanza())
                                .minutosTardanza(entity.getMinutosTardanza())
                                .observaciones(entity.getObservaciones())
                                .isEnabled(entity.getIsEnabled())
                                .createdAt(entity.getCreatedAt() != null
                                                ? entity.getCreatedAt().format(FORMATTER)
                                                : null)
                                .createdBy(entity.getCreatedBy())
                                .updatedAt(entity.getUpdatedAt() != null
                                                ? entity.getUpdatedAt().format(FORMATTER)
                                                : null)
                                .updatedBy(entity.getUpdatedBy())
                                .build();
        }

        public List<AsistenciaEntity> toEntityList(List<AsistenciaRequestDto> dtoList) {
                return dtoList.stream()
                                .map(this::toEntity)
                                .toList();
        }

        public List<AsistenciaResponseDto> toDtoList(List<AsistenciaEntity> entities) {
                return entities.stream()
                                .map(this::toDto)
                                .toList();
        }

}
