package com.example.financeiro.persistence.sql;

import com.example.financeiro.entity.UsuarioEntity;
import com.example.financeiro.repository.sql.UsuarioJpaRepository;
import com.example.financeiro.persistence.UsuarioRepository;
import com.example.financeiro.model.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UsuarioRepositorySqlAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository jpaRepository;

    public UsuarioRepositorySqlAdapter(UsuarioJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User findByEmail(String email) {
        return jpaRepository.findByEmailIgnoreCase(email)
                .map(this::toDomain)
                .orElse(null);
    }

    @Override
    public User findById(Long id) {
        return jpaRepository.findById(id)
                .map(this::toDomain)
                .orElse(null);
    }

    @Override
    public User create(String nome, String email, String senha) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setNome(nome);
        entity.setEmail(email);
        entity.setSenha(senha);
        // Valores padrão para um novo usuário
        entity.setNotificationsEnabled(true);
        entity.setCompactMode(false);
        entity.setAnimationsEnabled(true);

        UsuarioEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    @Override
    public User update(User user) {
        UsuarioEntity entity = toEntity(user);
        UsuarioEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    // --- CONVERSORES (MAPPERS) PARA O RECORD USER ---

    private User toDomain(UsuarioEntity entity) {
        return new User(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenha(),
                entity.getTelefone(),
                entity.getCpf(),
                entity.getTheme(),
                entity.getNotificationsEnabled() != null ? entity.getNotificationsEnabled() : true,
                entity.getCompactMode() != null ? entity.getCompactMode() : false,
                entity.getAnimationsEnabled() != null ? entity.getAnimationsEnabled() : true
        );
    }

    private UsuarioEntity toEntity(User user) {
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(user.id());
        entity.setNome(user.nome());
        entity.setEmail(user.email());
        entity.setSenha(user.senha());
        entity.setTelefone(user.telefone());
        entity.setCpf(user.cpf());
        entity.setTheme(user.theme());
        entity.setNotificationsEnabled(user.notificationsEnabled());
        entity.setCompactMode(user.compactMode());
        entity.setAnimationsEnabled(user.animationsEnabled());
        return entity;
    }
}