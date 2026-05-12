package com.example.financeiro.service;

import com.example.financeiro.dto.*;
import com.example.financeiro.model.Transaction;
import com.example.financeiro.model.User;
import com.example.financeiro.persistence.TransacaoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final TransacaoRepository transacaoRepository;
    private final GoalService goalService;

    public TransactionService(TransacaoRepository transacaoRepository, GoalService goalService) {
        this.transacaoRepository = transacaoRepository;
        this.goalService = goalService;
    }

    public List<Transaction> list(User user, String tipo, String categoria, LocalDate inicio, LocalDate fim) {
        return transacaoRepository.findByUserId(user.id()).stream()
                .filter(t -> tipo == null || tipo.isBlank() || t.tipo().equalsIgnoreCase(tipo))
                .filter(t -> categoria == null || categoria.isBlank() || t.categoria().equalsIgnoreCase(categoria))
                .filter(t -> inicio == null || !t.data().toLocalDate().isBefore(inicio))
                .filter(t -> fim == null || !t.data().toLocalDate().isAfter(fim))
                .sorted(Comparator.comparing(Transaction::data).reversed().thenComparing(Transaction::id).reversed())
                .toList();
    }

    public Transaction create(User user, TransactionRequest request) {
        return transacaoRepository.create(new Transaction(
                null,
                user.id(),
                request.descricao().trim(),
                request.tipo().name(),
                request.categoria().trim(),
                request.valor(),
                request.data().atStartOfDay()
        ));
    }

    public Transaction update(User user, Long id, TransactionRequest request) {
        return transacaoRepository.update(user.id(), id, new Transaction(
                id,
                user.id(),
                request.descricao().trim(),
                request.tipo().name(),
                request.categoria().trim(),
                request.valor(),
                request.data().atStartOfDay()
        ));
    }

    public void delete(User user, Long id) {
        transacaoRepository.delete(user.id(), id);
    }

    public DashboardResponse dashboard(User user, LocalDate inicio, LocalDate fim) {
        List<Transaction> transactions = list(user, null, null, inicio, fim);

        // Totais de Receitas e Despesas
        BigDecimal totalReceitas = transactions.stream()
                .filter(t -> "RECEITA".equalsIgnoreCase(t.tipo()))
                .map(Transaction::valor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalDespesas = transactions.stream()
                .filter(t -> "DESPESA".equalsIgnoreCase(t.tipo()))
                .map(Transaction::valor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Lógica de Saldos e Cofrinhos
        BigDecimal totalGuardadoCofrinhos = goalService.totalGuardado(user);
        BigDecimal saldoDisponivel = goalService.availableBalance(user);
        BigDecimal saldoTotal = saldoDisponivel.add(totalGuardadoCofrinhos);
        List<GoalResponse> metas = goalService.listGoals(user);

        // Agrupamento por Categoria (Gráfico de Pizza)
        List<CategoryTotalResponse> despesasPorCategoria = transactions.stream()
                .filter(t -> "DESPESA".equalsIgnoreCase(t.tipo()))
                .collect(Collectors.groupingBy(Transaction::categoria,
                        Collectors.reducing(BigDecimal.ZERO, Transaction::valor, BigDecimal::add)))
                .entrySet().stream()
                .map(e -> new CategoryTotalResponse(e.getKey(), e.getValue()))
                .toList();

        // Agrupamento por Mês (Gráficos de Linha/Barra)
        List<MonthlyTotalResponse> receitasPorMes = agruparPorMes(transactions, "RECEITA");
        List<MonthlyTotalResponse> despesasPorMes = agruparPorMes(transactions, "DESPESA");

        InsightResponse insights = new InsightResponse(
                transactions.size(),
                "Sua saúde financeira está estável.",
                BigDecimal.ZERO, "Nenhuma", BigDecimal.ZERO, BigDecimal.ZERO
        );

        return new DashboardResponse(
                saldoTotal,
                saldoDisponivel,
                totalGuardadoCofrinhos,
                totalReceitas,
                totalDespesas,
                receitasPorMes,
                despesasPorMes,
                despesasPorCategoria,
                Collections.emptyList(), // Comparativo Anual (Opcional)
                insights,
                metas
        );
    }

    private List<MonthlyTotalResponse> agruparPorMes(List<Transaction> transactions, String tipo) {
        return transactions.stream()
                .filter(t -> tipo.equalsIgnoreCase(t.tipo()))
                .collect(Collectors.groupingBy(
                        t -> t.data().getMonthValue() + "/" + t.data().getYear(), // Cria o label "5/2026"
                        Collectors.reducing(BigDecimal.ZERO, Transaction::valor, BigDecimal::add)
                ))
                .entrySet().stream()
                .map(e -> new MonthlyTotalResponse(e.getKey(), e.getValue())) // Agora os campos batem!
                .sorted(Comparator.comparing(MonthlyTotalResponse::label))
                .toList();
    }
}