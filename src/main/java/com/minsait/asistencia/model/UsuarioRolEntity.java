package com.minsait.asistencia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa la tabla USUARIO_ROL
 * Relación N:M entre roles y usuarios
 */
@Entity
@Table(name = "USUARIO_ROL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRolEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario_rol")
    @SequenceGenerator(name = "seq_usuario_rol", sequenceName = "SEQ_USUARIO_ROL", allocationSize = 1)
    @Column(name = "id_usuario_rol")
    private Long idUsuarioRol;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_rol")
    private RolEntity rol;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by")
    private String updatedBy;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
