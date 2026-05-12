package com.example.financeiro.repository.sql;

import com.example.financeiro.entity.TransacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransacaoJpaRepository extends JpaRepository<TransacaoEntity, Long> {

    // O guia pediu para buscar todas as transações de um usuário específico:
    List<TransacaoEntity> findAllByUserId(Long userId);
}