package br.com.gerenciador.config;

import io.github.cdimascio.dotenv.Dotenv;

public final class Env {
    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

    private Env() {}

    public static String get(String chave, String valorPadrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.isBlank()) {
            valor = dotenv.get(chave);
        }
        return valor == null || valor.isBlank() ? valorPadrao : valor;
    }
}
