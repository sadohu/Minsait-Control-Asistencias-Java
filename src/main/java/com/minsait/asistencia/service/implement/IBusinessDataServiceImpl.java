package com.minsait.asistencia.service.implement;

import java.util.List;

import org.springframework.stereotype.Service;

import com.minsait.asistencia.model.ConfiguracionEntity;
import com.minsait.asistencia.model.EstadoJustificacionEntity;
import com.minsait.asistencia.model.TipoJustificacionEntity;
import com.minsait.asistencia.model.TipoRegistroEntity;
import com.minsait.asistencia.repository.IConfiguracionRepository;
import com.minsait.asistencia.repository.IEstadoJustificacionRepository;
import com.minsait.asistencia.repository.ITipoJustificacionRepository;
import com.minsait.asistencia.repository.ITipoRegistroRepository;
import com.minsait.asistencia.service.IBusinessDataService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class IBusinessDataServiceImpl implements IBusinessDataService {

    private final IConfiguracionRepository configuracionRepository;
    private final IEstadoJustificacionRepository estadoJustificacionRepository;
    private final ITipoJustificacionRepository tipoJustificacionRepository;
    private final ITipoRegistroRepository tipoRegistroRepository;

    @Override
    public List<ConfiguracionEntity> obtenerConfiguraciones() {
        return configuracionRepository.findAll();
    }

    @Override
    public List<EstadoJustificacionEntity> obtenerEstadosJustificacion() {
        return estadoJustificacionRepository.findAll();
    }

    @Override
    public List<TipoJustificacionEntity> obtenerTiposAsistencia() {
        return tipoJustificacionRepository.findAll();
    }

    @Override
    public List<TipoRegistroEntity> obtenerTiposRegistro() {
        return tipoRegistroRepository.findAll();
    }

}
