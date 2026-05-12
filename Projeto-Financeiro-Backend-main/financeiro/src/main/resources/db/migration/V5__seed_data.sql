-- Usuário inicial (Senha: senha123 - Idealmente seria um hash em produção)
INSERT INTO usuarios (nome, email, senha, cpf, telefone, theme, notifications_enabled, compact_mode, animations_enabled)
VALUES ('Usuário Teste', 'teste@financeiro.com', 'senha123', '000.000.000-00', '83999999999', 'dark', true, false, true);

-- Transações iniciais (ID do usuário costuma ser 1 no primeiro insert)
INSERT INTO transacoes (user_id, descricao, tipo, categoria, valor, data)
VALUES
    (1, 'Salário Mensal', 'RECEITA', 'Trabalho', 5000.00, '2026-05-01 09:00:00'),
    (1, 'Aluguel', 'DESPESA', 'Moradia', 1200.00, '2026-05-05 10:00:00'),
    (1, 'Freelance Web', 'RECEITA', 'Trabalho', 1500.00, '2026-04-20 14:00:00');

-- Meta inicial
INSERT INTO cofrinhos (user_id, titulo, objetivo, valor_alvo, valor_guardado, prazo)
VALUES (1, 'Reserva de Emergência', 'Segurança financeira', 10000.00, 0.00, '2026-12-31');