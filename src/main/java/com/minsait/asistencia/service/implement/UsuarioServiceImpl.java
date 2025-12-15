package com.minsait.asistencia.service.implement;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.minsait.asistencia.dto.UsuarioRequestDto;
import com.minsait.asistencia.dto.UsuarioResponseDto;
import com.minsait.asistencia.exception.BadRequestException;
import com.minsait.asistencia.mapper.UsuarioMapper;
import com.minsait.asistencia.model.RolEntity;
import com.minsait.asistencia.model.UsuarioEntity;
import com.minsait.asistencia.model.UsuarioRolEntity;
import com.minsait.asistencia.repository.IRolRepository;
import com.minsait.asistencia.repository.IUsuarioRepository;
import com.minsait.asistencia.repository.IUsuarioRolRepository;
import com.minsait.asistencia.service.IAuthService;
import com.minsait.asistencia.service.IUsuarioService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UsuarioServiceImpl implements IUsuarioService {

        private final IUsuarioRepository usuarioRepository;
        private final IRolRepository rolRepository;
        private final IUsuarioRolRepository usuarioRolRepository;
        private final UsuarioMapper usuarioMapper;
        private final PasswordEncoder passwordEncoder;
        private final EntityManager entityManager;
        private final IAuthService authService;

        @Override
        public UsuarioResponseDto save(UsuarioRequestDto dto) {
                if (dto.getRoles() == null || dto.getRoles().isEmpty()) {
                        throw new BadRequestException("El usuario debe tener al menos un rol asignado.");
                }

                List<RolEntity> rolesExistentes = rolRepository.findAllById(dto.getRoles());
                if (rolesExistentes.size() != dto.getRoles().size()) {
                        throw new BadRequestException("Uno o más roles no existen.");
                }

                UsuarioEntity entity = usuarioMapper.toEntity(dto);
                String username = dto.getNombres().substring(0, 1).toLowerCase()
                                + dto.getApellidoPaterno().toLowerCase();
                entity.setUsername(username);
                entity.setPassword(passwordEncoder.encode(username));
                entity.setIsEnabled(true);
                entity.setCreatedBy(authService.getUsernameAutenticado());
                entity.setUpdatedBy(authService.getUsernameAutenticado());
                UsuarioEntity savedEntity = usuarioRepository.save(entity);

                // 4. Guardar relaciones en batch (1 query con saveAll)
                List<UsuarioRolEntity> usuarioRoles = rolesExistentes.stream()
                                .map(rol -> UsuarioRolEntity.builder()
                                                .usuario(savedEntity)
                                                .rol(rol)
                                                .build())
                                .toList();

                List<UsuarioRolEntity> savedRelationships = usuarioRolRepository.saveAll(usuarioRoles);

                // 5. Construir respuesta
                UsuarioResponseDto responseDto = usuarioMapper.toDto(savedEntity);
                responseDto.setRoles(savedRelationships.stream()
                                .map(UsuarioRolEntity::getRol)
                                .toList());

                return responseDto;
        }

        @Override
        public UsuarioResponseDto update(Long id, UsuarioRequestDto dto) {
                UsuarioEntity existing = usuarioRepository.findById(id)
                                .orElseThrow(() -> new BadRequestException("El usuario con ID " + id + " no existe."));

                UsuarioEntity entity = usuarioMapper.toEntity(dto);

                BeanUtils.copyProperties(entity, existing, "id", "createdAt");
                existing.setNombres(dto.getNombres());
                existing.setApellidoPaterno(dto.getApellidoPaterno());
                existing.setApellidoMaterno(dto.getApellidoMaterno());
                existing.setUpdatedBy(authService.getUsernameAutenticado());

                UsuarioEntity updatedUsuario = usuarioRepository.save(existing);
                return usuarioMapper.toDto(updatedUsuario);
        }

        @Override
        public UsuarioResponseDto findById(Long id) {
                UsuarioEntity usuario = usuarioRepository.findById(id)
                                .orElseThrow(() -> new BadRequestException("El usuario con ID " + id + " no existe."));

                String jpql = """
                                SELECT ur
                                FROM UsuarioRolEntity ur
                                JOIN FETCH ur.rol r
                                WHERE ur.usuario.idUsuario = :id
                                """;

                TypedQuery<UsuarioRolEntity> query = entityManager.createQuery(jpql, UsuarioRolEntity.class);
                query.setParameter("id", id);
                List<UsuarioRolEntity> usuarioRoles = query.getResultList();

                UsuarioResponseDto responseDto = usuarioMapper.toDto(usuario);
                responseDto.setRoles(usuarioRoles.stream()
                                .map(UsuarioRolEntity::getRol)
                                .toList());

                return responseDto;
        }

        @Override
        public UsuarioResponseDto delete(Long id) {
                UsuarioEntity existingUsuario = usuarioRepository.findById(id)
                                .orElseThrow(() -> new BadRequestException("El usuario con ID " + id + " no existe."));

                usuarioRepository.delete(existingUsuario);
                return usuarioMapper.toDto(existingUsuario);
        }

}
