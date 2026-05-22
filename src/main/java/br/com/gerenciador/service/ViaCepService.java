package br.com.gerenciador.service;

import br.com.gerenciador.model.Endereco;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCepService {
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public Endereco buscarEndereco(String cep) throws IOException, InterruptedException {
        String cepLimpo = cep == null ? "" : cep.replaceAll("\\D", "");
        if (!cepLimpo.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido. Digite 8 números.");
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/" + cepLimpo + "/json/"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("ViaCEP respondeu com status " + response.statusCode());
        }

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        if (json.has("erro") && json.get("erro").getAsBoolean()) {
            throw new IllegalArgumentException("CEP não encontrado no ViaCEP.");
        }

        return new Endereco(
                get(json, "cep"),
                get(json, "logradouro"),
                get(json, "bairro"),
                get(json, "localidade"),
                get(json, "uf")
        );
    }

    private String get(JsonObject json, String key) {
        return json.has(key) && !json.get(key).isJsonNull() ? json.get(key).getAsString() : "";
    }
}
