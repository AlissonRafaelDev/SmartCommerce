package com.example.financeiro.repository.sql;

import com.example.financeiro.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, Long> {

    // O seu guia pediu essa busca específica para o login:
    Optional<UsuarioEntity> findByEmailIgnoreCase(String email);

    // E essa para validar o CPF único:
    Optional<UsuarioEntity> findByCpf(String cpf);
}