package br.com.gerenciador.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory {
    private static final String HOST = Env.get("DB_HOST", "localhost");
    private static final String PORT = Env.get("DB_PORT", "3306");
    private static final String DB_NOME = Env.get("DB_NOME", "Gerenciador_cliente_pedido");
    private static final String USER = Env.get("DB_USER", "root");
    private static final String SENHA = Env.get("DB_SENHA", "");

    private ConnectionFactory() {}

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NOME
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Recife&characterEncoding=utf8";
        return DriverManager.getConnection(url, USER, SENHA);
    }

    public static Connection getServerConnection() throws SQLException {
        String url = "jdbc:mysql://" + HOST + ":" + PORT
                + "/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Recife&characterEncoding=utf8";
        return DriverManager.getConnection(url, USER, SENHA);
    }

    public static String getDatabaseName() {
        return DB_NOME;
    }
}
