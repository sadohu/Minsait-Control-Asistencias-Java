package com.minsait.asistencia.service;

import java.util.List;

import com.minsait.asistencia.model.ConfiguracionEntity;
import com.minsait.asistencia.model.EstadoJustificacionEntity;
import com.minsait.asistencia.model.TipoJustificacionEntity;
import com.minsait.asistencia.model.TipoRegistroEntity;

public interface IBusinessDataService {
    public List<ConfiguracionEntity> obtenerConfiguraciones();

    public List<EstadoJustificacionEntity> obtenerEstadosJustificacion();

    public List<TipoJustificacionEntity> obtenerTiposAsistencia();

    public List<TipoRegistroEntity> obtenerTiposRegistro();
}
