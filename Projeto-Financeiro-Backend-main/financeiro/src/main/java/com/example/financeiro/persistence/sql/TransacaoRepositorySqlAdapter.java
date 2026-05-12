package com.example.financeiro.persistence.sql;

import com.example.financeiro.entity.TransacaoEntity;
import com.example.financeiro.repository.sql.TransacaoJpaRepository;
import com.example.financeiro.persistence.TransacaoRepository;
import com.example.financeiro.model.Transaction;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Primary
public class TransacaoRepositorySqlAdapter implements TransacaoRepository {

    private final TransacaoJpaRepository jpaRepository;

    public TransacaoRepositorySqlAdapter(TransacaoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Transaction> findByUserId(Long userId) {
        return jpaRepository.findAllByUserId(userId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Transaction create(Transaction transaction) {
        TransacaoEntity entity = toEntity(transaction);
        TransacaoEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    @Override
    public Transaction update(Long userId, Long id, Transaction transaction) {
        TransacaoEntity entity = toEntity(transaction);
        entity.setId(id);
        entity.setUserId(userId);
        TransacaoEntity salvo = jpaRepository.save(entity);
        return toDomain(salvo);
    }

    @Override
    public void delete(Long userId, Long id) {
        jpaRepository.deleteById(id);
    }

    private Transaction toDomain(TransacaoEntity entity) {
        return new Transaction(
                entity.getId(),
                entity.getUserId(),
                entity.getDescricao(),
                entity.getTipo(),
                entity.getCategoria(),
                entity.getValor(),
                entity.getData()
        );
    }

    private TransacaoEntity toEntity(Transaction domain) {
        TransacaoEntity entity = new TransacaoEntity();
        entity.setId(domain.id());
        entity.setUserId(domain.userId());
        entity.setDescricao(domain.descricao());
        entity.setTipo(domain.tipo());
        entity.setCategoria(domain.categoria());
        entity.setValor(domain.valor());
        entity.setData(domain.data());
        return entity;
    }
}