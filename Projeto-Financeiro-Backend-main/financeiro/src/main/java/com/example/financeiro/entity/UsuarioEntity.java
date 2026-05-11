package com.example.financeiro.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String senha;

    private String telefone;

    @Column(unique = true)
    private String cpf;

    private String theme;

    @Column(name = "notifications_enabled")
    private Boolean notificationsEnabled;

    @Column(name = "compact_mode")
    private Boolean compactMode;

    @Column(name = "animations_enabled")
    private Boolean animationsEnabled;
}