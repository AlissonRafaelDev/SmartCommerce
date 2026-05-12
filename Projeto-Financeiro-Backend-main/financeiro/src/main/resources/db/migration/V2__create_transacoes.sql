CREATE TABLE transacoes (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            user_id BIGINT NOT NULL,
                            descricao VARCHAR(255) NOT NULL,
                            tipo VARCHAR(50) NOT NULL,
                            categoria VARCHAR(100),
                            valor DECIMAL(19, 2) NOT NULL,
                            data DATETIME NOT NULL,
                            CONSTRAINT fk_transacao_usuario FOREIGN KEY (user_id) REFERENCES usuarios(id)
);