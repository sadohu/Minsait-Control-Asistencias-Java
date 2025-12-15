package com.minsait.asistencia.service;

import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionesPendientesResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoRequestDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoResponseDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasRequestDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasResponseDto;

public interface IReporteService {

    HistorialAsistenciaResponseDto reporteHistorialAsistencias(HistorialAsistenciaRequestDto dto);

    ResumenAsistenciasResponseDto reporteEstadisticoPorUsuario(ResumenAsistenciasRequestDto dto);

    ReporteAsistenciasPeriodoResponseDto reporteAsistenciasPeriodo(ReporteAsistenciasPeriodoRequestDto dto);

    JustificacionesPendientesResponseDto consultarJustificacionesPendiente();

    HistorialAsistenciaResponseDto consultarJustificacionesPorUsuario(HistorialAsistenciaRequestDto dto);
}
