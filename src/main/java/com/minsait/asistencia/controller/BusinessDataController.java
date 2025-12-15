package com.minsait.asistencia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.minsait.asistencia.model.ConfiguracionEntity;
import com.minsait.asistencia.model.EstadoJustificacionEntity;
import com.minsait.asistencia.model.TipoJustificacionEntity;
import com.minsait.asistencia.model.TipoRegistroEntity;
import com.minsait.asistencia.service.IBusinessDataService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/business-data")
@AllArgsConstructor
public class BusinessDataController {

    private final IBusinessDataService businessDataService;

    @GetMapping("/configuraciones")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ConfiguracionEntity>> obtenerConfiguraciones() {
        return ResponseEntity.status(HttpStatus.OK).body(businessDataService.obtenerConfiguraciones());
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    @GetMapping("/estados-justificacion")
    public ResponseEntity<List<EstadoJustificacionEntity>> obtenerEstadosJustificacion() {
        return ResponseEntity.status(HttpStatus.OK).body(businessDataService.obtenerEstadosJustificacion());
    }

    @GetMapping("/tipos-asistencia")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<List<TipoJustificacionEntity>> obtenerTiposAsistencia() {
        return ResponseEntity.status(HttpStatus.OK).body(businessDataService.obtenerTiposAsistencia());
    }

    @GetMapping("/tipos-registro")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLEADO')")
    public ResponseEntity<List<TipoRegistroEntity>> obtenerTiposRegistro() {
        return ResponseEntity.status(HttpStatus.OK).body(businessDataService.obtenerTiposRegistro());
    }

}
