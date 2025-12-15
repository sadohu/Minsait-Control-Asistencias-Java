package com.minsait.asistencia.service;

import com.minsait.asistencia.dto.asistencia.AsistenciaHoyResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckInOrOutRequestDto;
import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudResponseDto;

/**
 * Interfaz de servicio para operaciones de negocio relacionadas con asistencias
 */
public interface IAsistenciaService {

    public CheckInResponseDto checkIn(CheckInOrOutRequestDto dto);

    public CheckOutResponseDto checkOut(CheckInOrOutRequestDto dto);

    public JustificacionSolicitudResponseDto solicitarJustificacion(JustificacionSolicitudRequestDto dto);

    public JustificacionGestionResponseDto gestionarJustificacion(JustificacionGestionRequestDto dto);

    public AsistenciaHoyResponseDto asistenciaHoy();
}
