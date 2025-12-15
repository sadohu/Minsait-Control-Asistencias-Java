package com.minsait.asistencia.service.implement;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.minsait.asistencia.service.IAuthService;

@Service
public class AuthServiceImpl implements IAuthService {

    @Override
    public Long getIdUsuarioAutenticado() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return userDetails.getIdUsuario();
    }

    @Override
    public String getUsernameAutenticado() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return userDetails.getUsername();
    }

}
