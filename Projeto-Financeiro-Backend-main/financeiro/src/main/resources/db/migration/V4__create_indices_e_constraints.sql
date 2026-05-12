-- Garante que não existam dois usuários com o mesmo e-mail no banco
ALTER TABLE usuarios ADD CONSTRAINT uk_usuario_email UNIQUE (email);

-- Garante que o CPF seja único quando informado
ALTER TABLE usuarios ADD CONSTRAINT uk_usuario_cpf UNIQUE (cpf);

-- Cria um índice para agilizar as consultas de transações por usuário
CREATE INDEX idx_transacao_user_data ON transacoes (user_id, data);