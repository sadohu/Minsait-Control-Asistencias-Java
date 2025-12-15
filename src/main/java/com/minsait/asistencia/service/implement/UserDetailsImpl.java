package com.minsait.asistencia.service.implement;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.minsait.asistencia.model.UsuarioEntity;
import com.minsait.asistencia.model.UsuarioRolEntity;

public class UserDetailsImpl implements UserDetails {

    private UsuarioEntity usuario;
    private List<UsuarioRolEntity> usuarioRoles;

    public UserDetailsImpl(UsuarioEntity usuario, List<UsuarioRolEntity> usuarioRoles) {
        this.usuario = usuario;
        this.usuarioRoles = usuarioRoles;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        // List<UserRols> userRols = userRoleRepository.getRolesByUser(user.getId());

        if (usuarioRoles.size() == 0) {
            return List.of();
        }

        var authorities = usuarioRoles.stream()
                .map(usuarioRol -> new SimpleGrantedAuthority("ROLE_" + usuarioRol.getRol().getCodigo()))
                .toList();

        return authorities;
    }

    @Override
    public String getPassword() {
        return usuario.getPassword();
    }

    @Override
    public String getUsername() {
        return usuario.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return usuario.getIsEnabled();
    }

    public Long getIdUsuario() {
        return usuario.getIdUsuario();
    }

}
