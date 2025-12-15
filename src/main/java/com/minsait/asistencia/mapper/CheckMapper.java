package com.minsait.asistencia.mapper;

import java.sql.Timestamp;

import org.springframework.stereotype.Component;

import com.minsait.asistencia.dto.asistencia.CheckInResponseDto;
import com.minsait.asistencia.dto.asistencia.CheckOutResponseDto;

@Component
public class CheckMapper {
    public CheckInResponseDto toCheckInDto(Long idAsistencia, Integer esTardanzaInt, Integer minutosTardanza,
            String mensaje, Timestamp fecha) {
        Boolean esTardanza = esTardanzaInt != null && esTardanzaInt == 1;

        String tiempoTardanzaFormateado = null;
        if (minutosTardanza != null && minutosTardanza > 0) {
            int horas = minutosTardanza / 60;
            int minutos = minutosTardanza % 60;
            tiempoTardanzaFormateado = String.format("%02d:%02d", horas, minutos);
        }

        return CheckInResponseDto.builder()
                .idAsistencia(idAsistencia)
                .esTardanza(esTardanza)
                .tiempoTardanza(tiempoTardanzaFormateado)
                .mensaje(mensaje)
                .fecha(fecha.toString())
                .build();
    }

    public CheckOutResponseDto toCheckOutDto(Long idAsistencia, Integer horasTrabajadasInt, String mensaje,
            Timestamp fecha) {
        return CheckOutResponseDto.builder()
                .idAsistencia(idAsistencia)
                .horasTrabajadas(horasTrabajadasInt)
                .mensaje(mensaje)
                .fecha(fecha.toString())
                .build();
    }
}
