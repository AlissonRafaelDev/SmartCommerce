package com.example.financeiro.repository.sql;

import com.example.financeiro.entity.CofrinhoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CofrinhoJpaRepository extends JpaRepository<CofrinhoEntity, Long> {

    // Buscar todos os cofrinhos de um usuário:
    List<CofrinhoEntity> findAllByUserId(Long userId);
}