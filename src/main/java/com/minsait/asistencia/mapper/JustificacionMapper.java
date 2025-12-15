package com.minsait.asistencia.mapper;

import com.minsait.asistencia.dto.JustificacionRequestDto;
import com.minsait.asistencia.dto.JustificacionResponseDto;
import com.minsait.asistencia.model.AsistenciaEntity;
import com.minsait.asistencia.model.EstadoJustificacionEntity;
import com.minsait.asistencia.model.JustificacionEntity;
import com.minsait.asistencia.model.TipoJustificacionEntity;
import com.minsait.asistencia.model.UsuarioEntity;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Mapper para convertir entre JustificacionEntity y DTOs
 */
@Component
public class JustificacionMapper {

    // private static final DateTimeFormatter DATE_FORMATTER =
    // DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public JustificacionEntity toEntity(JustificacionRequestDto dto) {
        return JustificacionEntity.builder()
                .usuario(dto.getIdSolicitante() != null
                        ? UsuarioEntity.builder().idUsuario(dto.getIdSolicitante()).build()
                        : null)
                .asistencia(dto.getIdAsistencia() != null
                        ? AsistenciaEntity.builder().idAsistencia(dto.getIdAsistencia()).build()
                        : null)
                .tipoJustificacion(dto.getIdTipoJustificacion() != null
                        ? TipoJustificacionEntity.builder().idTipoJustificacion(dto.getIdTipoJustificacion()).build()
                        : null)
                .estadoJustificacion(dto.getIdEstadoJustificacion() != null
                        ? EstadoJustificacionEntity.builder().idEstadoJustificacion(dto.getIdEstadoJustificacion())
                                .build()
                        : null)
                .motivo(dto.getMotivo())
                .aprobador(dto.getIdAprobador() != null
                        ? UsuarioEntity.builder().idUsuario(dto.getIdAprobador()).build()
                        : null)
                .comentarioAprobador(dto.getComentarioAprobador())
                .build();
    }

    public JustificacionResponseDto toDto(JustificacionEntity entity) {
        return JustificacionResponseDto.builder()
                .idJustificacion(entity.getIdJustificacion())
                .idSolicitante(entity.getUsuario() != null
                        ? entity.getUsuario().getIdUsuario()
                        : null)
                .solicitante(entity.getUsuario() != null
                        ? entity.getUsuario().getNombreCompleto()
                        : null)
                .idAsistencia(entity.getAsistencia() != null
                        ? entity.getAsistencia().getIdAsistencia()
                        : null)
                .idTipoJustificacion(entity.getTipoJustificacion() != null
                        ? entity.getTipoJustificacion().getIdTipoJustificacion()
                        : null)
                .tipo(entity.getTipoJustificacion() != null
                        ? entity.getTipoJustificacion().getNombre()
                        : null)
                .idEstadoJustificacion(entity.getEstadoJustificacion() != null
                        ? entity.getEstadoJustificacion().getIdEstadoJustificacion()
                        : null)
                .estado(entity.getEstadoJustificacion() != null
                        ? entity.getEstadoJustificacion().getNombre()
                        : null)
                .motivo(entity.getMotivo())
                .fechaSolicitud(entity.getFechaSolicitud() != null
                        ? entity.getFechaSolicitud().format(FORMATTER)
                        : null)
                .idAprobador(entity.getAprobador() != null
                        ? entity.getAprobador().getIdUsuario()
                        : null)
                .aprobador(entity.getAprobador() != null
                        ? entity.getAprobador().getNombreCompleto()
                        : null)
                .fechaAprobacion(entity.getFechaAprobacion() != null
                        ? entity.getFechaAprobacion().format(FORMATTER)
                        : null)
                .comentarioAprobador(entity.getComentarioAprobador())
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

    public List<JustificacionResponseDto> toDtoList(List<JustificacionEntity> entities) {
        return entities.stream()
                .map(this::toDto)
                .toList();
    }

    public List<JustificacionEntity> toEntityList(List<JustificacionRequestDto> dtoList) {
        return dtoList.stream()
                .map(this::toEntity)
                .toList();
    }
}
