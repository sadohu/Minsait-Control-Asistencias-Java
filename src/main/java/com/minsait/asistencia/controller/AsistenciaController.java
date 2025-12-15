package com.minsait.asistencia.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.minsait.asistencia.dto.asistencia.AsistenciaHoyResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckInOrOutRequestDto;
import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudResponseDto;
import com.minsait.asistencia.service.IAsistenciaService;
import com.minsait.asistencia.service.IReporteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/asistencia")
@RequiredArgsConstructor
public class AsistenciaController {

    private final IAsistenciaService asistenciaService;
    private final IReporteService reporteService;

    @PostMapping("/checkin")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<CheckInResponseDto> checkIn(@Valid @RequestBody CheckInOrOutRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(asistenciaService.checkIn(dto));
    }

    @PostMapping("/checkout")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<CheckOutResponseDto> checkOut(@Valid @RequestBody CheckInOrOutRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(asistenciaService.checkOut(dto));
    }

    @PostMapping("/historial")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<HistorialAsistenciaResponseDto> getHistorial(
            @Valid @RequestBody HistorialAsistenciaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.reporteHistorialAsistencias(dto));
    }

    @PostMapping("/justificaciones_solicitud")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<JustificacionSolicitudResponseDto> justificacionesSolicitud(
            @Valid @RequestBody JustificacionSolicitudRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(asistenciaService.solicitarJustificacion(dto));
    }

    @PostMapping("/justificaciones_aprobacion")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<JustificacionGestionResponseDto> justificacionGestion(
            @Valid @RequestBody JustificacionGestionRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(asistenciaService.gestionarJustificacion(dto));
    }

    @GetMapping("/hoy")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<AsistenciaHoyResponseDto> asistenciaHoy() {
        return ResponseEntity.status(HttpStatus.OK).body(asistenciaService.asistenciaHoy());
    }
}
