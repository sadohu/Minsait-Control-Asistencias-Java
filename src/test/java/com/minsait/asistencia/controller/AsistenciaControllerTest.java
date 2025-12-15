package com.minsait.asistencia.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.minsait.asistencia.dto.asistencia.CheckInOrOutRequestDto;
import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionGestionResponseDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudRequestDto;
import com.minsait.asistencia.dto.asistencia.JustificacionSolicitudResponseDto;
import com.minsait.asistencia.service.IAsistenciaService;

@ExtendWith(MockitoExtension.class)
public class AsistenciaControllerTest {

        @InjectMocks
        AsistenciaController asistenciaController;

        @Mock
        IAsistenciaService asistenciaService;

        private CheckInOrOutRequestDto checkInRequestDto;
        private CheckInResponseDto checkInResponseDto;
        private CheckOutResponseDto checkOutResponseDto;
        private JustificacionSolicitudRequestDto justificacionSolicitudRequestDto;
        private JustificacionSolicitudResponseDto justificacionSolicitudResponseDto;
        private JustificacionGestionRequestDto justificacionGestionRequestDto;
        private JustificacionGestionResponseDto justificacionGestionResponseDto;

        @BeforeEach
        public void setUp() {
                // Set up - CheckInOrOutRequestDto
                checkInRequestDto = new CheckInOrOutRequestDto();
                checkInRequestDto.setIdTipoRegistro(1L);

                // Set up - CheckInResponseDto
                checkInResponseDto = CheckInResponseDto.builder()
                                .idAsistencia(1L)
                                .esTardanza(false)
                                .tiempoTardanza(null)
                                .mensaje("Check-in registrado exitosamente")
                                .build();

                // Set up - CheckOutResponseDto
                checkOutResponseDto = CheckOutResponseDto.builder()
                                .idAsistencia(1L)

                                .horasTrabajadas(510)
                                .mensaje("Check-out registrado exitosamente")
                                .build();

                // Set up - JustificacionSolicitudRequestDto
                justificacionSolicitudRequestDto = JustificacionSolicitudRequestDto.builder()
                                .idAsistencia(1L)
                                .idTipoJustificacion(1L)
                                .motivo("Tráfico pesado en la vía")
                                .build();

                // Set up - JustificacionSolicitudResponseDto
                justificacionSolicitudResponseDto = JustificacionSolicitudResponseDto.builder()
                                .idJustificacion(1L)
                                .mensaje("Justificación solicitada exitosamente")
                                .build();

                // Set up - JustificacionGestionRequestDto
                justificacionGestionRequestDto = JustificacionGestionRequestDto.builder()
                                .idJustificacion(1L)
                                .accion(2) // APROBAR
                                .comentario("Aprobado por el supervisor")
                                .build();

                // Set up - JustificacionGestionResponseDto
                justificacionGestionResponseDto = JustificacionGestionResponseDto.builder()
                                .estadoNuevo("APROBADA")
                                .mensaje("Justificación aprobada exitosamente")
                                .build();
        }

        // ====================================
        // CHECK-IN TESTS
        // ====================================

        @Test
        void testCheckIn_HappyPath() {
                // Mockeamos el servicio
                when(asistenciaService.checkIn(checkInRequestDto)).thenReturn(checkInResponseDto);

                // Ejecutamos el método a testear
                ResponseEntity<CheckInResponseDto> response = asistenciaController.checkIn(checkInRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(HttpStatus.OK, response.getStatusCode());
                assertNotNull(response.getBody());
                assertEquals(1L, response.getBody().getIdAsistencia());
                assertEquals("Check-in registrado exitosamente",
                                response.getBody().getMensaje());

                // Verificamos que el método del servicio fue llamado
                verify(asistenciaService, times(1)).checkIn(checkInRequestDto);
        }

        // ====================================
        // CHECK-OUT TESTS
        // ====================================

        @Test
        void testCheckOut_HappyPath() {
                // Mockeamos el servicio
                when(asistenciaService.checkOut(checkInRequestDto)).thenReturn(checkOutResponseDto);

                // Ejecutamos el método a testear
                ResponseEntity<CheckOutResponseDto> response = asistenciaController.checkOut(checkInRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(HttpStatus.OK, response.getStatusCode());
                assertNotNull(response.getBody());
                assertEquals(1L, response.getBody().getIdAsistencia());
                assertEquals("Check-out registrado exitosamente",
                                response.getBody().getMensaje());

                // Verificamos que el método del servicio fue llamado
                verify(asistenciaService, times(1)).checkOut(checkInRequestDto);
        }

        // ====================================
        // SOLICITAR JUSTIFICACION TESTS
        // ====================================

        @Test
        void testSolicitarJustificacion_HappyPath() {
                // Mockeamos el servicio
                when(asistenciaService.solicitarJustificacion(justificacionSolicitudRequestDto))
                                .thenReturn(justificacionSolicitudResponseDto);

                // Ejecutamos el método a testear
                ResponseEntity<JustificacionSolicitudResponseDto> response = asistenciaController
                                .justificacionesSolicitud(justificacionSolicitudRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(HttpStatus.OK, response.getStatusCode());
                assertNotNull(response.getBody());
                assertEquals(1L, response.getBody().getIdJustificacion());
                assertEquals("Justificación solicitada exitosamente",
                                response.getBody().getMensaje());

                // Verificamos que el método del servicio fue llamado
                verify(asistenciaService,
                                times(1)).solicitarJustificacion(justificacionSolicitudRequestDto);
        }

        // ====================================
        // GESTIONAR JUSTIFICACION TESTS
        // ====================================

        @Test
        void testGestionarJustificacion_HappyPath() {
                // Mockeamos el servicio
                when(asistenciaService.gestionarJustificacion(justificacionGestionRequestDto))
                                .thenReturn(justificacionGestionResponseDto);

                // Ejecutamos el método a testear
                ResponseEntity<JustificacionGestionResponseDto> response = asistenciaController
                                .justificacionGestion(justificacionGestionRequestDto);

                // Verificaciones
                assertNotNull(response);
                assertEquals(HttpStatus.OK, response.getStatusCode());
                assertNotNull(response.getBody());
                assertEquals("APROBADA", response.getBody().getEstadoNuevo());
                assertEquals("Justificación aprobada exitosamente",
                                response.getBody().getMensaje());

                // Verificamos que el método del servicio fue llamado
                verify(asistenciaService,
                                times(1)).gestionarJustificacion(justificacionGestionRequestDto);
        }
}
