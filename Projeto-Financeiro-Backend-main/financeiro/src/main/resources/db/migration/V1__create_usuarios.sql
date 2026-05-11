CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nome VARCHAR(255) NOT NULL,
                          email VARCHAR(255) NOT NULL UNIQUE,
                          senha VARCHAR(255) NOT NULL,
                          telefone VARCHAR(20),
                          cpf VARCHAR(14) UNIQUE,
                          theme VARCHAR(50),
                          notifications_enabled BOOLEAN DEFAULT TRUE,
                          compact_mode BOOLEAN DEFAULT FALSE,
                          animations_enabled BOOLEAN DEFAULT TRUE
);