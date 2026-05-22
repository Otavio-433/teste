package br.com.gerenciador.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class CriarDB {
    private CriarDB() {}

    public static void iniciar() {
        try (Connection serverConnection = ConnectionFactory.getServerConnection();
             Statement statement = serverConnection.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS " + ConnectionFactory.getDatabaseName()
                    + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar banco de dados. Confira o .env e se o MySQL está ligado.", e);
        }

        try (Connection connection = ConnectionFactory.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS clientes (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        nome VARCHAR(120) NOT NULL,
                        email VARCHAR(120) NOT NULL UNIQUE,
                        telefone VARCHAR(12) NOT NULL,
                        cep VARCHAR(9) NOT NULL,
                        logradouro VARCHAR(150),
                        bairro VARCHAR(100),
                        cidade VARCHAR(100),
                        uf CHAR(2),
                        criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """);

            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS pedidos (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        cliente_id INT NOT NULL,
                        descricao VARCHAR(255) NOT NULL,
                        valor DECIMAL(10,2) NOT NULL,
                        status VARCHAR(30) NOT NULL,
                        criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        CONSTRAINT fk_pedidos_clientes FOREIGN KEY (cliente_id)
                            REFERENCES clientes(id)
                            ON DELETE CASCADE
                    )
                    """);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar tabelas do projeto.", e);
        }
    }
}
