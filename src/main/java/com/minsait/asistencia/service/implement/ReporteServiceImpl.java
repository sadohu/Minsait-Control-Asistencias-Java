package com.minsait.asistencia.service.implement;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionesPendientesResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoRequestDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoResponseDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasRequestDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasResponseDto;
import com.minsait.asistencia.mapper.HistorialAsistenciaMapper;
import com.minsait.asistencia.mapper.JustificacionesPendientesMapper;
import com.minsait.asistencia.mapper.ReporteAsistenciasPeriodoMapper;
import com.minsait.asistencia.mapper.ResumenAsistenciasMapper;
import com.minsait.asistencia.service.IAuthService;
import com.minsait.asistencia.service.IReporteService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ReporteServiceImpl implements IReporteService {

    private final EntityManager entityManager;
    private final IAuthService authService;
    private final HistorialAsistenciaMapper historialAsistenciaMapper;
    private final ResumenAsistenciasMapper resumenAsistenciasMapper;
    private final ReporteAsistenciasPeriodoMapper reporteAsistenciasPeriodoMapper;
    private final JustificacionesPendientesMapper justificacionesPendientesMapper;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Date parseStringToDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        LocalDate localDate = LocalDate.parse(dateStr, DATE_FORMATTER);
        return Date.valueOf(localDate);
    }

    @Override
    public HistorialAsistenciaResponseDto reporteHistorialAsistencias(HistorialAsistenciaRequestDto dto) {
        String procedureName = "PKG_CONSULTAS.sp_consultar_historial_asistencias";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_id_usuario_consulta", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_id_usuario_sesion", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_fecha_inicio", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_fecha_fin", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_solo_tardanzas", Integer.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        sp.registerStoredProcedureParameter("p_total_registros", Integer.class, ParameterMode.OUT);

        sp.setParameter("p_id_usuario_consulta",
                dto.getIdUsuarioConsulta() == null ? authService.getIdUsuarioAutenticado()
                        : dto.getIdUsuarioConsulta());
        sp.setParameter("p_id_usuario_sesion", dto.getIdUsuarioConsulta() == -1 ? 1L
                : authService.getIdUsuarioAutenticado());
        sp.setParameter("p_fecha_inicio", parseStringToDate(dto.getFechaInicio()));
        sp.setParameter("p_fecha_fin", parseStringToDate(dto.getFechaFin()));
        sp.setParameter("p_solo_tardanzas", dto.getSoloTardanzas() != null ? (dto.getSoloTardanzas() ? 1 : 0) : null);
        sp.execute();

        @SuppressWarnings("unchecked")
        List<Object[]> results = sp.getResultList();
        Integer totalRegistros = (Integer) sp.getOutputParameterValue("p_total_registros");

        return historialAsistenciaMapper.toDto(results, totalRegistros);
    }

    @Override
    public ResumenAsistenciasResponseDto reporteEstadisticoPorUsuario(ResumenAsistenciasRequestDto dto) {
        String procedureName = "PKG_CONSULTAS.sp_obtener_resumen_asistencias";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        // Registrar parámetros de entrada y salida
        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_fecha_inicio", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_fecha_fin", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_total_dias", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_total_tardanzas", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_promedio_min", Integer.class, ParameterMode.OUT);

        sp.setParameter("p_id_usuario", dto.getIdUsuarioConsulta() == null ? authService.getIdUsuarioAutenticado()
                : dto.getIdUsuarioConsulta());
        sp.setParameter("p_fecha_inicio", parseStringToDate(dto.getFechaInicio()));
        sp.setParameter("p_fecha_fin", parseStringToDate(dto.getFechaFin()));
        sp.execute();

        Integer totalDias = (Integer) sp.getOutputParameterValue("p_total_dias");
        Integer totalTardanzas = (Integer) sp.getOutputParameterValue("p_total_tardanzas");
        Integer promedioMin = (Integer) sp.getOutputParameterValue("p_promedio_min");

        return resumenAsistenciasMapper.toDto(totalDias, totalTardanzas, promedioMin);
    }

    @Override
    public ReporteAsistenciasPeriodoResponseDto reporteAsistenciasPeriodo(ReporteAsistenciasPeriodoRequestDto dto) {
        String procedureName = "PKG_CONSULTAS.sp_reporte_asistencias_periodo";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_fecha_inicio", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_fecha_fin", Date.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        sp.registerStoredProcedureParameter("p_total_empleados", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_total_asistencias", Integer.class, ParameterMode.OUT);
        sp.registerStoredProcedureParameter("p_porcentaje_puntualidad", Integer.class, ParameterMode.OUT);

        sp.setParameter("p_fecha_inicio", parseStringToDate(dto.getFechaInicio()));
        sp.setParameter("p_fecha_fin", parseStringToDate(dto.getFechaFin()));
        sp.execute();

        @SuppressWarnings("unchecked")
        List<Object[]> results = sp.getResultList();
        Integer totalEmpleados = (Integer) sp.getOutputParameterValue("p_total_empleados");
        Integer totalAsistencias = (Integer) sp.getOutputParameterValue("p_total_asistencias");
        Integer porcentajePuntualidad = (Integer) sp.getOutputParameterValue("p_porcentaje_puntualidad");

        return reporteAsistenciasPeriodoMapper.toDto(results, totalEmpleados,
                totalAsistencias, porcentajePuntualidad);
    }

    @Override
    public JustificacionesPendientesResponseDto consultarJustificacionesPendiente() {
        String procedureName = "PKG_CONSULTAS.sp_consultar_justificaciones_pendientes";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        sp.registerStoredProcedureParameter("p_total_pendientes", Integer.class, ParameterMode.OUT);

        sp.execute();

        @SuppressWarnings("unchecked")
        List<Object[]> results = sp.getResultList();
        Integer totalPendientes = (Integer) sp.getOutputParameterValue("p_total_pendientes");

        return justificacionesPendientesMapper.toDto(results, totalPendientes);
    }

    @Override
    public HistorialAsistenciaResponseDto consultarJustificacionesPorUsuario(HistorialAsistenciaRequestDto dto) {
        String procedureName = "PKG_CONSULTAS.sp_consultar_justificaciones_usuario";
        StoredProcedureQuery sp = entityManager.createStoredProcedureQuery(procedureName);

        sp.registerStoredProcedureParameter("p_id_usuario", Long.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_estado", String.class, ParameterMode.IN);
        sp.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);

        sp.setParameter("p_id_usuario", dto.getIdUsuarioConsulta());
        sp.setParameter("p_estado", null);
        sp.execute();

        @SuppressWarnings("unchecked")
        List<Object[]> results = sp.getResultList();

        return HistorialAsistenciaResponseDto.builder()
                .registros(List.of())
                .totalRegistros(results.size())
                .build();
    }

}
