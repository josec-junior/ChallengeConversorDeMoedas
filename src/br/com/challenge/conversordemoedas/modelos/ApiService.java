package br.com.challenge.conversordemoedas.modelos;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ApiService {

    public DadosConversao realizarConversao(String moedaBase, String moedaDestino, double valorInicial) {
        String apiKey = System.getenv("API_KEY");

        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + moedaBase + "/" + moedaDestino + "/"
                + valorInicial;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        Gson gson = new Gson();

        try {
            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            JsonElement element = JsonParser.parseString(response.body());
            JsonObject objectRoot = element.getAsJsonObject();
            return gson.fromJson(objectRoot, DadosConversao.class);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}