package com.example.financeiro.persistence.sql;

import com.example.financeiro.entity.CofrinhoEntity;
import com.example.financeiro.repository.sql.CofrinhoJpaRepository;
import com.example.financeiro.persistence.CofrinhoRepository;
import com.example.financeiro.model.FinancialGoal;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Primary
public class CofrinhoRepositorySqlAdapter implements CofrinhoRepository {

    private final CofrinhoJpaRepository jpaRepository;

    public CofrinhoRepositorySqlAdapter(CofrinhoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<FinancialGoal> findByUserId(Long userId) {
        return jpaRepository.findAllByUserId(userId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public FinancialGoal create(FinancialGoal goal) {
        CofrinhoEntity entity = toEntity(goal);
        CofrinhoEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    @Override
    public FinancialGoal update(Long userId, Long id, FinancialGoal goal) {
        CofrinhoEntity entity = toEntity(goal);
        entity.setId(id);
        entity.setUserId(userId);
        CofrinhoEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    @Override
    public void delete(Long userId, Long id) {
        jpaRepository.deleteById(id);
    }

    // --- MAPPERS ---
    private FinancialGoal toDomain(CofrinhoEntity entity) {
        return new FinancialGoal(
                entity.getId(),
                entity.getUserId(),
                entity.getTitulo(),
                entity.getObjetivo(),
                entity.getValorAlvo(),
                entity.getValorGuardado(),
                entity.getPrazo()
        );
    }

    private CofrinhoEntity toEntity(FinancialGoal domain) {
        CofrinhoEntity entity = new CofrinhoEntity();
        entity.setId(domain.id());
        entity.setUserId(domain.userId());
        entity.setTitulo(domain.titulo());
        entity.setObjetivo(domain.objetivo());
        entity.setValorAlvo(domain.valorAlvo());
        entity.setValorGuardado(domain.valorGuardado());
        entity.setPrazo(domain.prazo());
        return entity;
    }
}