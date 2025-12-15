package com.minsait.asistencia.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionesPendientesResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoRequestDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoResponseDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasRequestDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasResponseDto;
import com.minsait.asistencia.service.IReporteService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/reportes")
@AllArgsConstructor
public class ReporteController {

    private final IReporteService reporteService;

    @PostMapping("/historial")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<HistorialAsistenciaResponseDto> reporteHistorialAsistencias(
            @Valid @RequestBody HistorialAsistenciaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.reporteHistorialAsistencias(dto));
    }

    @PostMapping("/resumen")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<ResumenAsistenciasResponseDto> reporteEstadisticoPorUsuario(
            @Valid @RequestBody ResumenAsistenciasRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.reporteEstadisticoPorUsuario(dto));
    }

    @PostMapping("/periodo")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ReporteAsistenciasPeriodoResponseDto> reporteAsistenciasPeriodo(
            @Valid @RequestBody ReporteAsistenciasPeriodoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.reporteAsistenciasPeriodo(dto));
    }

    @GetMapping("/justificaciones/pendientes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<JustificacionesPendientesResponseDto> consultarJustificacionesPendientes() {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.consultarJustificacionesPendiente());
    }

    @PostMapping("/justificaciones/usuario")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<HistorialAsistenciaResponseDto> consultarJustificacionesPorUsuario(
            @Valid @RequestBody HistorialAsistenciaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reporteService.consultarJustificacionesPorUsuario(dto));
    }
}
