package com.minsait.asistencia.service.implement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.persistence.EntityManager;
import jakarta.persistence.StoredProcedureQuery;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.minsait.asistencia.dto.asistencia.CheckInOrOutRequestDto;
import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudResponseDto;
import com.minsait.asistencia.mapper.CheckMapper;
import com.minsait.asistencia.model.UsuarioEntity;
import com.minsait.asistencia.repository.IUsuarioRepository;
import com.minsait.asistencia.service.IAuthService;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class AsistenciaServiceImplTest {

        @InjectMocks
        AsistenciaServiceImpl asistenciaService;

        @Mock
        EntityManager entityManager;

        @Mock
        CheckMapper checkMapper;

        @Mock
        IUsuarioRepository usuarioRepository;

        @Mock
        IAuthService authService;

        @Mock
        StoredProcedureQuery storedProcedureQuery;

        private CheckInOrOutRequestDto checkInRequestDto;
        private CheckInResponseDto checkInResponseDto;
        private CheckInOrOutRequestDto checkOutRequestDto;
        private CheckOutResponseDto checkOutResponseDto;
        private JustificacionSolicitudRequestDto justificacionSolicitudRequestDto;
        private JustificacionGestionRequestDto justificacionGestionRequestDto;
        private UsuarioEntity usuarioEntity;

        @BeforeEach
        public void setUp() {
                // Set up - CheckInOrOutRequestDto
                checkInRequestDto = CheckInOrOutRequestDto.builder()
                                .idTipoRegistro(1L)
                                .qrToken("MOCK_QR_TOKEN")
                                .build();

                // Set up - CheckInResponseDto
                checkInResponseDto = CheckInResponseDto.builder()
                                .idAsistencia(100L)
                                .esTardanza(false)
                                .tiempoTardanza("00:00:00")
                                .mensaje("Check-in exitoso")
                                .build();

                // Set up - CheckInOrOutRequestDto for checkout
                checkOutRequestDto = CheckInOrOutRequestDto.builder()
                                .idTipoRegistro(1L)
                                .qrToken("MOCK_QR_TOKEN")
                                .build();

                // Set up - CheckOutResponseDto
                checkOutResponseDto = CheckOutResponseDto.builder()
                                .idAsistencia(100L)
                                // Convertir a Integer
                                .horasTrabajadas(510)
                                // .horasTrabajadas("08:30:00")
                                .mensaje("Check-out exitoso")
                                .build();

                // Set up - JustificacionSolicitudRequestDto
                justificacionSolicitudRequestDto = JustificacionSolicitudRequestDto.builder()
                                .idAsistencia(100L)
                                .idTipoJustificacion(1L)
                                .motivo("Tráfico pesado")
                                .build();

                // Set up - JustificacionGestionRequestDto
                justificacionGestionRequestDto = JustificacionGestionRequestDto.builder()
                                .idJustificacion(50L)
                                .accion(2)
                                .comentario("Aprobado")
                                .build();

                // Set up - UsuarioEntity
                usuarioEntity = new UsuarioEntity();
                usuarioEntity.setIdUsuario(1L);
                usuarioEntity.setNombres("Juan");
                usuarioEntity.setApellidoPaterno("Pérez");
                usuarioEntity.setApellidoMaterno("González");
        }

        // ====================================
        // CHECK-IN TESTS
        // ====================================

        @Test
        void testCheckIn_HappyPath() {
                // Mock authService
                when(authService.getIdUsuarioAutenticado()).thenReturn(1L);
                when(authService.getUsernameAutenticado()).thenReturn("testuser");

                // Mock usuarioRepository
                usuarioEntity.setIsEnabled(true);
                when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioEntity));

                // Mocks
                when(entityManager.createStoredProcedureQuery("PKG_ASISTENCIA.sp_registrar_checkin"))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                                any(), any()))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.setParameter(anyString(),
                                any())).thenReturn(storedProcedureQuery);

                // Mock de output parameters del stored procedure
                when(storedProcedureQuery.getOutputParameterValue("p_id_asistencia")).thenReturn(100L);
                when(storedProcedureQuery.getOutputParameterValue("p_es_tardanza")).thenReturn(0);
                when(storedProcedureQuery.getOutputParameterValue("p_minutos_tardanza")).thenReturn(0);
                when(storedProcedureQuery.getOutputParameterValue("p_mensaje")).thenReturn("Check-in exitoso");

                // Mock del mapper
                when(checkMapper.toCheckInDto(100L, 0, 0, "Check-in exitoso", any()))
                                .thenReturn(checkInResponseDto);

                // Ejecutamos el método a testear
                CheckInResponseDto response = asistenciaService.checkIn(checkInRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(100L, response.getIdAsistencia());
                assertEquals(false, response.getEsTardanza());
                assertEquals("Check-in exitoso", response.getMensaje());

                // Verificamos que el stored procedure fue ejecutado
                verify(storedProcedureQuery, times(1)).execute();
                verify(checkMapper, times(1)).toCheckInDto(100L, 0, 0, "Check-in exitoso", any());
        }

        // ====================================
        // CHECK-OUT TESTS
        // ====================================

        @Test
        void testCheckOut_HappyPath() {
                // Mock authService
                when(authService.getIdUsuarioAutenticado()).thenReturn(1L);
                when(authService.getUsernameAutenticado()).thenReturn("testuser");

                // Mocks
                when(entityManager.createStoredProcedureQuery("PKG_ASISTENCIA.sp_registrar_checkout"))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                                any(), any()))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.setParameter(anyString(),
                                any())).thenReturn(storedProcedureQuery);

                // Mock de output parameters del stored procedure
                when(storedProcedureQuery.getOutputParameterValue("p_id_asistencia")).thenReturn(100L);
                when(storedProcedureQuery.getOutputParameterValue("p_horas_trabajadas")).thenReturn(8);
                when(storedProcedureQuery.getOutputParameterValue("p_mensaje")).thenReturn("Check-out exitoso");

                // Mock del mapper
                when(checkMapper.toCheckOutDto(100L, 8, "Check-out exitoso", any()))
                                .thenReturn(checkOutResponseDto);

                // Ejecutamos el método a testear
                CheckOutResponseDto response = asistenciaService.checkOut(checkOutRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(100L, response.getIdAsistencia());
                assertEquals(510, response.getHorasTrabajadas());
                assertEquals("Check-out exitoso", response.getMensaje());

                // Verificamos que el stored procedure fue ejecutado
                verify(storedProcedureQuery, times(1)).execute();
                verify(checkMapper, times(1)).toCheckOutDto(100L, 510, "Check-out exitoso", any());
        }

        // ====================================
        // SOLICITUD JUSTIFICACION TESTS
        // ====================================

        @Test
        void testSolicitarJustificacion_HappyPath() {
                // Mock authService
                when(authService.getIdUsuarioAutenticado()).thenReturn(1L);

                // Mocks
                when(entityManager.createStoredProcedureQuery("PKG_JUSTIFICACION.sp_solicitar_justificacion"))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                                any(), any()))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.setParameter(anyString(),
                                any())).thenReturn(storedProcedureQuery);

                // Mock de output parameters del stored procedure
                when(storedProcedureQuery.getOutputParameterValue("p_id_justificacion")).thenReturn(1L);
                when(storedProcedureQuery.getOutputParameterValue("p_mensaje"))
                                .thenReturn("Justificación registrada exitosamente");

                // Ejecutamos el método a testear
                JustificacionSolicitudResponseDto response = asistenciaService
                                .solicitarJustificacion(justificacionSolicitudRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals("Justificación registrada exitosamente", response.getMensaje());

                // Verificamos que el stored procedure fue ejecutado
                verify(storedProcedureQuery, times(1)).execute();
        }

        // ====================================
        // GESTION JUSTIFICACION TESTS
        // ====================================

        @Test
        void testGestionarJustificacion_HappyPath() {
                // Mock authService
                when(authService.getIdUsuarioAutenticado()).thenReturn(1L);

                // Mocks
                when(entityManager.createStoredProcedureQuery("PKG_JUSTIFICACION.sp_procesar_justificacion"))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.registerStoredProcedureParameter(anyString(),
                                any(), any()))
                                .thenReturn(storedProcedureQuery);
                when(storedProcedureQuery.setParameter(anyString(),
                                any())).thenReturn(storedProcedureQuery);

                // Mock de output parameters del stored procedure
                when(storedProcedureQuery.getOutputParameterValue("p_estado_nuevo")).thenReturn("APROBADO");
                when(storedProcedureQuery.getOutputParameterValue("p_mensaje"))
                                .thenReturn("Justificación gestionada correctamente");

                // Ejecutamos el método a testear
                JustificacionGestionResponseDto response = asistenciaService
                                .gestionarJustificacion(justificacionGestionRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals("Justificación gestionada correctamente", response.getMensaje());

                // Verificamos que el stored procedure fue ejecutado
                verify(storedProcedureQuery, times(1)).execute();
        }
}
