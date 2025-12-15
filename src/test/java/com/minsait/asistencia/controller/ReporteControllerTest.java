package com.minsait.asistencia.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRequestDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaResponseDto;
import com.minsait.asistencia.dto.asistencia.HistorialAsistenciaRow;
import com.minsait.asistencia.dto.asistencia.JustificacionPendienteRowDto;
import com.minsait.asistencia.dto.asistencia.JustificacionesPendientesResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoRequestDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciasPeriodoResponseDto;
import com.minsait.asistencia.dto.asistencia.ReporteAsistenciaPeriodoRowDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasRequestDto;
import com.minsait.asistencia.dto.asistencia.ResumenAsistenciasResponseDto;
import com.minsait.asistencia.service.IReporteService;

@ExtendWith(MockitoExtension.class)
public class ReporteControllerTest {

    @InjectMocks
    ReporteController reporteController;

    @Mock
    IReporteService reporteService;

    private HistorialAsistenciaRequestDto historialRequestDto;
    private HistorialAsistenciaResponseDto historialResponseDto;
    private ResumenAsistenciasRequestDto resumenRequestDto;
    private ResumenAsistenciasResponseDto resumenResponseDto;
    private ReporteAsistenciasPeriodoRequestDto periodoRequestDto;
    private ReporteAsistenciasPeriodoResponseDto periodoResponseDto;
    private JustificacionesPendientesResponseDto justificacionesPendientesResponseDto;

    @BeforeEach
    public void setUp() {
        // Set up - HistorialAsistenciaRequestDto
        historialRequestDto = HistorialAsistenciaRequestDto.builder()
                .fechaInicio("01/01/2025")
                .fechaFin("31/01/2025")
                .build();

        // Set up - HistorialAsistenciaResponseDto
        List<HistorialAsistenciaRow> historialList = Arrays.asList(
                HistorialAsistenciaRow.builder()
                        .idAsistencia(1L)
                        .fechaCheckin("15/01/2025 08:00:00")
                        .fechaCheckout("15/01/2025 17:00:00")
                        .esTardanza(false)
                        .build(),
                HistorialAsistenciaRow.builder()
                        .idAsistencia(2L)
                        .fechaCheckin("16/01/2025 08:15:00")
                        .fechaCheckout("16/01/2025 17:05:00")
                        .esTardanza(true)
                        .build());
        historialResponseDto = HistorialAsistenciaResponseDto.builder()
                .registros(historialList)
                .totalRegistros(2)
                .build();

        // Set up - ResumenAsistenciasRequestDto
        resumenRequestDto = ResumenAsistenciasRequestDto.builder()
                .fechaInicio("01/01/2025")
                .fechaFin("31/01/2025")
                .build();

        // Set up - ResumenAsistenciasResponseDto
        resumenResponseDto = ResumenAsistenciasResponseDto.builder()
                .totalDias(20)
                .totalTardanzas(3)
                .promedioMinutosTardanza(15)
                .build();

        // Set up - ReporteAsistenciasPeriodoRequestDto
        periodoRequestDto = ReporteAsistenciasPeriodoRequestDto.builder()
                .fechaInicio("01/01/2025")
                .fechaFin("31/01/2025")
                .build();

        // Set up - ReporteAsistenciasPeriodoResponseDto
        List<ReporteAsistenciaPeriodoRowDto> periodoList = Arrays.asList(
                ReporteAsistenciaPeriodoRowDto.builder()
                        .idUsuario(1L)
                        .nombreCompleto("Juan Pérez")
                        .totalAsistencias(20)
                        .totalTardanzas(2)
                        .promedioMinutosTardanza(15)
                        .build(),
                ReporteAsistenciaPeriodoRowDto.builder()
                        .idUsuario(2L)
                        .nombreCompleto("María González")
                        .totalAsistencias(22)
                        .totalTardanzas(1)
                        .promedioMinutosTardanza(10)
                        .build());
        periodoResponseDto = ReporteAsistenciasPeriodoResponseDto.builder()
                .registros(periodoList)
                .totalEmpleados(2)
                .totalAsistencias(42)
                .porcentajePuntualidad(95)
                .build();

        // Set up - JustificacionesPendientesResponseDto
        List<JustificacionPendienteRowDto> justificacionesList = Arrays.asList(
                JustificacionPendienteRowDto.builder()
                        .idJustificacion(1L)
                        .motivo("Tráfico pesado")
                        .fechaSolicitud("10/01/2025 09:00:00")
                        .idUsuario(1L)
                        .empleadoNombre("Juan Pérez")
                        .tipoJustificacionCodigo("TARD")
                        .tipoJustificacionNombre("Tardanza")
                        .idAsistencia(10L)
                        .fechaCheckin("10/01/2025 08:15:00")
                        .esTardanza(1)
                        .minutosTardanza(15)
                        .diasPendiente(5)
                        .build());
        justificacionesPendientesResponseDto = JustificacionesPendientesResponseDto.builder()
                .registros(justificacionesList)
                .totalPendientes(1)
                .build();
    }

    // ====================================
    // REPORTE HISTORIAL ASISTENCIAS TESTS
    // ====================================

    @Test
    void testReporteHistorialAsistencias_HappyPath() {
        // Mockeamos el servicio
        when(reporteService.reporteHistorialAsistencias(historialRequestDto)).thenReturn(historialResponseDto);

        // Ejecutamos el método a testear
        ResponseEntity<HistorialAsistenciaResponseDto> response = reporteController
                .reporteHistorialAsistencias(historialRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().getRegistros().size());
        assertEquals(2, response.getBody().getTotalRegistros());

        // Verificamos que el método del servicio fue llamado
        verify(reporteService,
                times(1)).reporteHistorialAsistencias(historialRequestDto);
    }

    // ====================================
    // REPORTE ESTADISTICO POR USUARIO TESTS
    // ====================================

    @Test
    void testReporteEstadisticoPorUsuario_HappyPath() {
        // Mockeamos el servicio
        when(reporteService.reporteEstadisticoPorUsuario(resumenRequestDto)).thenReturn(resumenResponseDto);

        // Ejecutamos el método a testear
        ResponseEntity<ResumenAsistenciasResponseDto> response = reporteController
                .reporteEstadisticoPorUsuario(resumenRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(20, response.getBody().getTotalDias());
        assertEquals(3, response.getBody().getTotalTardanzas());

        // Verificamos que el método del servicio fue llamado
        verify(reporteService,
                times(1)).reporteEstadisticoPorUsuario(resumenRequestDto);
    }

    // ====================================
    // REPORTE ASISTENCIAS PERIODO TESTS
    // ====================================

    @Test
    void testReporteAsistenciasPeriodo_HappyPath() {
        // Mockeamos el servicio
        when(reporteService.reporteAsistenciasPeriodo(periodoRequestDto)).thenReturn(periodoResponseDto);

        // Ejecutamos el método a testear
        ResponseEntity<ReporteAsistenciasPeriodoResponseDto> response = reporteController
                .reporteAsistenciasPeriodo(periodoRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().getRegistros().size());
        assertEquals(2, response.getBody().getTotalEmpleados());

        // Verificamos que el método del servicio fue llamado
        verify(reporteService,
                times(1)).reporteAsistenciasPeriodo(periodoRequestDto);
    }

    // ====================================
    // CONSULTAR JUSTIFICACIONES PENDIENTES TESTS
    // ====================================

    @Test
    void testConsultarJustificacionesPendientes_HappyPath() {
        // Mockeamos el servicio
        when(reporteService.consultarJustificacionesPendiente()).thenReturn(justificacionesPendientesResponseDto);

        // Ejecutamos el método a testear
        ResponseEntity<JustificacionesPendientesResponseDto> response = reporteController
                .consultarJustificacionesPendientes();

        // Verificaciones
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getRegistros().size());
        assertEquals(1, response.getBody().getTotalPendientes());

        // Verificamos que el método del servicio fue llamado
        verify(reporteService, times(1)).consultarJustificacionesPendiente();
    }

    // ====================================
    // CONSULTAR JUSTIFICACIONES POR USUARIO TESTS
    // ====================================

    @Test
    void testConsultarJustificacionesPorUsuario_HappyPath() {
        // Mockeamos el servicio
        when(reporteService.consultarJustificacionesPorUsuario(historialRequestDto))
                .thenReturn(historialResponseDto);

        // Ejecutamos el método a testear
        ResponseEntity<HistorialAsistenciaResponseDto> response = reporteController
                .consultarJustificacionesPorUsuario(historialRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().getRegistros().size());

        // Verificamos que el método del servicio fue llamado
        verify(reporteService,
                times(1)).consultarJustificacionesPorUsuario(historialRequestDto);
    }
}
