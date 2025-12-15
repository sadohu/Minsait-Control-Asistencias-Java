package com.minsait.asistencia.service.implement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.StoredProcedureQuery;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
import com.minsait.asistencia.mapper.HistorialAsistenciaMapper;
import com.minsait.asistencia.mapper.JustificacionesPendientesMapper;
import com.minsait.asistencia.mapper.ReporteAsistenciasPeriodoMapper;
import com.minsait.asistencia.mapper.ResumenAsistenciasMapper;
import com.minsait.asistencia.service.IAuthService;

@ExtendWith(MockitoExtension.class)
public class ReporteServiceImplTest {

    @InjectMocks
    ReporteServiceImpl reporteService;

    @Mock
    EntityManager entityManager;

    @Mock
    HistorialAsistenciaMapper historialMapper;

    @Mock
    ResumenAsistenciasMapper resumenMapper;

    @Mock
    ReporteAsistenciasPeriodoMapper periodoMapper;

    @Mock
    JustificacionesPendientesMapper justificacionesPendientesMapper;

    @Mock
    IAuthService authService;

    @Mock
    StoredProcedureQuery storedProcedureQuery;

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

    @SuppressWarnings("unchecked")
    @Test
    void testReporteHistorialAsistencias_HappyPath() { // Mock authService
        when(authService.getIdUsuarioAutenticado()).thenReturn(1L);
        // Mocks
        when(entityManager.createStoredProcedureQuery("PKG_CONSULTAS.sp_consultar_historial_asistencias"))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                any(), any()))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.setParameter(anyString(),
                any())).thenReturn(storedProcedureQuery);

        // Mock de output parameters del stored procedure
        when(storedProcedureQuery.getOutputParameterValue("p_total_registros")).thenReturn(2);
        when(storedProcedureQuery.getResultList()).thenReturn(List.of());

        // Mock del mapper
        when(historialMapper.toDto(any(List.class),
                eq(2))).thenReturn(historialResponseDto);

        // Ejecutamos el método a testear
        HistorialAsistenciaResponseDto response = reporteService.reporteHistorialAsistencias(historialRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertNotNull(response.getRegistros());
        assertEquals(2, response.getRegistros().size());
        assertEquals(2, response.getTotalRegistros());

        // Verificamos que el stored procedure fue ejecutado
        verify(storedProcedureQuery, times(1)).execute();
        verify(historialMapper, times(1)).toDto(any(List.class), eq(2));
    }

    // ====================================
    // REPORTE ESTADISTICO POR USUARIO TESTS
    // ====================================

    @Test
    void testReporteEstadisticoPorUsuario_HappyPath() {
        // Mocks
        when(entityManager.createStoredProcedureQuery("PKG_CONSULTAS.sp_obtener_resumen_asistencias"))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                any(), any()))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.setParameter(anyString(),
                any())).thenReturn(storedProcedureQuery);

        // Mock de output parameters del stored procedure
        when(storedProcedureQuery.getOutputParameterValue("p_total_dias")).thenReturn(20);
        when(storedProcedureQuery.getOutputParameterValue("p_total_tardanzas")).thenReturn(3);
        when(storedProcedureQuery.getOutputParameterValue("p_promedio_min")).thenReturn(15);

        // Mock del mapper
        when(resumenMapper.toDto(eq(20), eq(3),
                eq(15))).thenReturn(resumenResponseDto);

        // Ejecutamos el método a testear
        ResumenAsistenciasResponseDto response = reporteService.reporteEstadisticoPorUsuario(resumenRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertEquals(20, response.getTotalDias());
        assertEquals(3, response.getTotalTardanzas());
        assertEquals(15, response.getPromedioMinutosTardanza());

        // Verificamos que el stored procedure fue ejecutado
        verify(storedProcedureQuery, times(1)).execute();
        verify(resumenMapper, times(1)).toDto(eq(20), eq(3), eq(15));
    }

    // ====================================
    // REPORTE ASISTENCIAS PERIODO TESTS
    // ====================================

    @SuppressWarnings("unchecked")
    @Test
    void testReporteAsistenciasPeriodo_HappyPath() {
        // Mocks
        when(entityManager.createStoredProcedureQuery("PKG_CONSULTAS.sp_reporte_asistencias_periodo"))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                any(), any()))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.setParameter(anyString(),
                any())).thenReturn(storedProcedureQuery);

        // Mock de output parameters del stored procedure
        when(storedProcedureQuery.getOutputParameterValue("p_total_empleados")).thenReturn(2);
        when(storedProcedureQuery.getOutputParameterValue("p_total_asistencias")).thenReturn(42);
        when(storedProcedureQuery.getOutputParameterValue("p_porcentaje_puntualidad")).thenReturn(95);
        when(storedProcedureQuery.getResultList()).thenReturn(List.of());

        // Mock del mapper
        when(periodoMapper.toDto(any(List.class), eq(2), eq(42),
                eq(95))).thenReturn(periodoResponseDto);

        // Ejecutamos el método a testear
        ReporteAsistenciasPeriodoResponseDto response = reporteService.reporteAsistenciasPeriodo(periodoRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertNotNull(response.getRegistros());
        assertEquals(2, response.getRegistros().size());
        assertEquals(2, response.getTotalEmpleados());
        assertEquals(42, response.getTotalAsistencias());

        // Verificamos que el stored procedure fue ejecutado
        verify(storedProcedureQuery, times(1)).execute();
        verify(periodoMapper, times(1)).toDto(any(List.class), eq(2), eq(42),
                eq(95));
    }

    // ====================================
    // CONSULTAR JUSTIFICACIONES PENDIENTES TESTS
    // ====================================

    @SuppressWarnings("unchecked")
    @Test
    void testConsultarJustificacionesPendiente_HappyPath() {
        // Mocks
        when(entityManager.createStoredProcedureQuery("PKG_CONSULTAS.sp_consultar_justificaciones_pendientes"))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                any(), any()))
                .thenReturn(storedProcedureQuery);

        // Mock de output parameters del stored procedure
        when(storedProcedureQuery.getOutputParameterValue("p_total_pendientes")).thenReturn(1);
        when(storedProcedureQuery.getResultList()).thenReturn(List.of());

        // Mock del mapper
        when(justificacionesPendientesMapper.toDto(any(List.class),
                eq(1))).thenReturn(justificacionesPendientesResponseDto);

        // Ejecutamos el método a testear
        JustificacionesPendientesResponseDto response = reporteService.consultarJustificacionesPendiente();

        // Verificaciones
        assertNotNull(response);
        assertNotNull(response.getRegistros());
        assertEquals(1, response.getRegistros().size());
        assertEquals(1, response.getTotalPendientes());

        // Verificamos que el stored procedure fue ejecutado
        verify(storedProcedureQuery, times(1)).execute();
        verify(justificacionesPendientesMapper, times(1)).toDto(any(List.class),
                eq(1));
    }

    // ====================================
    // CONSULTAR JUSTIFICACIONES POR USUARIO TESTS
    // ====================================

    @Test
    void testConsultarJustificacionesPorUsuario_HappyPath() {
        // Mocks
        when(entityManager.createStoredProcedureQuery("PKG_CONSULTAS.sp_consultar_justificaciones_usuario"))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                any(), any()))
                .thenReturn(storedProcedureQuery);
        when(storedProcedureQuery.setParameter(anyString(),
                any())).thenReturn(storedProcedureQuery);

        // Mock de output parameters del stored procedure
        when(storedProcedureQuery.getResultList()).thenReturn(Arrays.asList(new Object[] {}, new Object[] {}));

        // Ejecutamos el método a testear
        HistorialAsistenciaResponseDto response = reporteService
                .consultarJustificacionesPorUsuario(historialRequestDto);

        // Verificaciones
        assertNotNull(response);
        assertNotNull(response.getRegistros());
        assertEquals(0, response.getRegistros().size()); // Service returns empty list
        assertEquals(2, response.getTotalRegistros()); // Total from results.size()

        // Verificamos que el stored procedure fue ejecutado
        verify(storedProcedureQuery, times(1)).execute();
    }
}
