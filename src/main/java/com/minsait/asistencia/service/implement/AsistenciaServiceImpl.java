package com.minsait.asistencia.service.implement;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.stereotype.Service;

import com.minsait.asistencia.dto.asistencia.AsistenciaHoyResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckInOrOutRequestDto;
import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudResponseDto;
import com.minsait.asistencia.mapper.AsistenciaMapper;
import com.minsait.asistencia.mapper.CheckMapper;
import com.minsait.asistencia.model.AsistenciaEntity;
import com.minsait.asistencia.model.UsuarioEntity;
import com.minsait.asistencia.repository.IUsuarioRepository;
import com.minsait.asistencia.service.IAsistenciaService;
import com.minsait.asistencia.service.IAuthService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AsistenciaServiceImpl implements IAsistenciaService {

    private final EntityManager entityManager;
    private final IAuthService authService;
    private final IUsuarioRepository usuarioRepository;
    private final AsistenciaMapper asistenciaMapper;
    private final CheckMapper checkMapper;

    @Override
    public CheckInResponseDto checkIn(CheckInOrOutRequestDto dto) {
        Long idUsuario = authService.getIdUsuarioAutenticado();
        UsuarioEntity exists = usuarioRepository.findById(idUsuario).orElseThrow(
                () -> new RuntimeException("Usuario no encontrado"));

        if (!exists.getIsEnabled()) {
            throw new RuntimeException("El usuario no está habilitado para registrar asistencias.");
        }

        if (dto.getIdTipoRegistro() != 1 && dto.getIdTipoRegistro() != 2) {
            throw new RuntimeException("El tipo de registro es inválido.");
        }

        String procedureName = "PKG_ASISTENCIA.sp_registrar_checkin";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_username", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_tipo_registro", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_observaciones", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_id_asistencia", Long.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_es_tardanza", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_minutos_tardanza", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_mensaje", String.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_fecha_checkin", Timestamp.class, ParameterMode.OUT);

        String tipoRegistroStr = null;
        if (dto.getIdTipoRegistro() != null) {
            if (dto.getIdTipoRegistro() == 1) {
                tipoRegistroStr = "BOTON";
            } else if (dto.getIdTipoRegistro() == 2) {
                tipoRegistroStr = "QR";
            }
        }

        sp.setParameter("p_id_usuario", idUsuario);
        sp.setParameter("p_username", authService.getUsernameAutenticado());
        sp.setParameter("p_tipo_registro", tipoRegistroStr);
        sp.setParameter("p_observaciones", null);
        sp.execute();
        Long idAsistencia = (Long) sp.getOutputParameterValue("p_id_asistencia");
        Integer esTardanzaInt = (Integer) sp.getOutputParameterValue("p_es_tardanza");
        Integer minutosTardanza = (Integer) sp.getOutputParameterValue("p_minutos_tardanza");
        String mensaje = (String) sp.getOutputParameterValue("p_mensaje");
        Timestamp fecha = (Timestamp) sp.getOutputParameterValue("p_fecha_checkin");

        return checkMapper.toCheckInDto(idAsistencia, esTardanzaInt, minutosTardanza, mensaje, fecha);
    }

    @Override
    public CheckOutResponseDto checkOut(CheckInOrOutRequestDto dto) {
        if (dto.getIdTipoRegistro() != 1 && dto.getIdTipoRegistro() != 2) {
            throw new RuntimeException("El tipo de registro es inválido.");
        }

        String procedureName = "PKG_ASISTENCIA.sp_registrar_checkout";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_username", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_id_asistencia", Long.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_horas_trabajadas", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_mensaje", String.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_fecha_checkin", Timestamp.class, ParameterMode.OUT);

        sp.setParameter("p_id_usuario", authService.getIdUsuarioAutenticado());
        sp.setParameter("p_username", authService.getUsernameAutenticado());
        sp.execute();

        Long idAsistencia = (Long) sp.getOutputParameterValue("p_id_asistencia");
        Integer horasTrabajadasInt = (Integer) sp.getOutputParameterValue("p_horas_trabajadas");
        String mensaje = (String) sp.getOutputParameterValue("p_mensaje");
        Timestamp fecha = (Timestamp) sp.getOutputParameterValue("p_fecha_checkin");

        return checkMapper.toCheckOutDto(idAsistencia, horasTrabajadasInt, mensaje, fecha);
    }

    @Override
    public JustificacionSolicitudResponseDto solicitarJustificacion(JustificacionSolicitudRequestDto dto) {
        if (dto.getIdTipoJustificacion() != 1 && dto.getIdTipoJustificacion() != 2
                && dto.getIdTipoJustificacion() != 3) {
            throw new RuntimeException("El tipo de justificación es inválido.");
        }

        String tipoJustificacion = null;
        if (dto.getIdTipoJustificacion() != null) {
            if (dto.getIdTipoJustificacion() == 1) {
                tipoJustificacion = "TARDANZA";
            } else if (dto.getIdTipoJustificacion() == 2) {
                tipoJustificacion = "AUSENCIA";
            } else if (dto.getIdTipoJustificacion() == 3) {
                tipoJustificacion = "PERMISO";
            }
        }

        String procedureName = "PKG_JUSTIFICACION.sp_solicitar_justificacion";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        // Parametros de entrada y salida
        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_username", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_id_asistencia", Integer.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_tipo_justificacion", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_motivo", String.class, ParameterMode.IN);

        sp.registerStoredProcedureParameter("p_id_justificacion", Long.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_mensaje", String.class, ParameterMode.OUT);

        sp.setParameter("p_id_usuario", authService.getIdUsuarioAutenticado());
        sp.setParameter("p_username", authService.getUsernameAutenticado());
        sp.setParameter("p_id_asistencia", authService.getIdUsuarioAutenticado());
        sp.setParameter("p_tipo_justificacion", tipoJustificacion);
        sp.setParameter("p_motivo", dto.getMotivo());
        sp.execute();

        Long idJustificacion = (Long) sp.getOutputParameterValue("p_id_justificacion");
        String mensaje = (String) sp.getOutputParameterValue("p_mensaje");

        return JustificacionSolicitudResponseDto.builder()
                .idJustificacion(idJustificacion)
                .mensaje(mensaje)
                .build();
    }

    @Override
    public JustificacionGestionResponseDto gestionarJustificacion(JustificacionGestionRequestDto dto) {
        if (dto.getAccion() != 2 && dto.getAccion() != 3) {
            throw new RuntimeException("El tipo de acción es inválido.");
        }

        String tipoJustificacion = null;
        if (dto.getAccion() != null) {
            if (dto.getAccion() == 1) {
                tipoJustificacion = "PENDIENTE";
            } else if (dto.getAccion() == 2) {
                tipoJustificacion = "APROBAR";
            } else if (dto.getAccion() == 3) {
                tipoJustificacion = "RECHAZAR";
            }
        }

        String procedureName = "PKG_JUSTIFICACION.sp_procesar_justificacion";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_id_justificacion", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_id_aprobador", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_username", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_accion", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_comentario", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_estado_nuevo", String.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_mensaje", String.class, ParameterMode.OUT);

        sp.setParameter("p_id_justificacion", dto.getIdJustificacion());
        sp.setParameter("p_id_aprobador", authService.getIdUsuarioAutenticado());
        sp.setParameter("p_username", authService.getUsernameAutenticado());
        sp.setParameter("p_accion", tipoJustificacion);
        sp.setParameter("p_comentario", dto.getComentario());
        sp.execute();

        String estadoNuevo = (String) sp.getOutputParameterValue("p_estado_nuevo");
        String mensaje = (String) sp.getOutputParameterValue("p_mensaje");

        return JustificacionGestionResponseDto.builder()
                .estadoNuevo(estadoNuevo)
                .mensaje(mensaje)
                .build();
    }

    @Override
    public AsistenciaHoyResponseDto asistenciaHoy() {
        Long idUsuario = authService.getIdUsuarioAutenticado();
        String procedureName = "PKG_ASISTENCIA.sp_consultar_estado_asistencia_hoy";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);
        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_tiene_asistencia", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_marcar_disponible", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_tipo_marcacion", String.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        sp.setParameter("p_id_usuario", idUsuario);
        sp.execute();

        Integer tieneAsistencia = (Integer) sp.getOutputParameterValue("p_tiene_asistencia");
        Integer marcarDisponible = (Integer) sp.getOutputParameterValue("p_marcar_disponible");
        String tipoMarcacion = (String) sp.getOutputParameterValue("p_tipo_marcacion");
        @SuppressWarnings("unchecked")
        List<Object[]> row = sp.getResultList();

        AsistenciaEntity asistencia = null;
        if (row != null && !row.isEmpty()) {
            Object[] record = row.get(0);
            asistencia = AsistenciaEntity.builder()
                    .idAsistencia(record[0] != null ? ((Number) record[0]).longValue() : null)
                    .fechaCheckin(record[1] != null ? ((Timestamp) record[1]).toLocalDateTime() : null)
                    .fechaCheckout(record[2] != null ? ((Timestamp) record[2]).toLocalDateTime() : null)
                    .esTardanza(record[3] != null && ((Number) record[3]).intValue() == 1)
                    .minutosTardanza(record[4] != null ? ((Number) record[4]).intValue() : null)
                    .observaciones(record[5] != null ? (String) record[5] : null)
                    .build();
        }

        AsistenciaHoyResponseDto response = AsistenciaHoyResponseDto.builder()
                .tieneAsistencia(tieneAsistencia != null && tieneAsistencia == 1)
                .marcarDisponible(marcarDisponible != null && marcarDisponible == 1)
                .tipoMarcacion(tipoMarcacion)
                .asistencia(asistencia != null ? asistenciaMapper.toDto(asistencia) : null)
                .build();

        return response;
    }

}
