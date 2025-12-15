package com.minsait.asistencia.service.implement;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.minsait.asistencia.model.UsuarioEntity;
import com.minsait.asistencia.repository.IUsuarioRepository;
import com.minsait.asistencia.repository.IUsuarioRolRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final IUsuarioRepository usuarioRepository;
    private final IUsuarioRolRepository usuarioRolRepository;

    public UserDetailsServiceImpl(IUsuarioRepository usuarioRepository, IUsuarioRolRepository usuarioRolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioRolRepository = usuarioRolRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UsuarioEntity user = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        var userRols = usuarioRolRepository.findByUsuarioIdUsuario(user.getIdUsuario());

        return new UserDetailsImpl(user, userRols);

    }

}
