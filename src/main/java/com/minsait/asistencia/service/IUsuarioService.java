package com.minsait.asistencia.service;

import com.minsait.asistencia.common.ICrudCommonsDto;
import com.minsait.asistencia.dto.UsuarioRequestDto;
import com.minsait.asistencia.dto.UsuarioResponseDto;

/**
 * Interfaz de servicio para operaciones de negocio relacionadas con usuarios
 */
public interface IUsuarioService extends ICrudCommonsDto<UsuarioRequestDto, UsuarioResponseDto, Long> {

}
