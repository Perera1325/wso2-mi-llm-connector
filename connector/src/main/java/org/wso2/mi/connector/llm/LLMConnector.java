package org.wso2.mi.connector.llm;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class LLMConnector {

    private String apiKey;
    private String endpoint;

    public LLMConnector(String apiKey, String endpoint) {
        this.apiKey = apiKey;
        this.endpoint = endpoint;
    }

    public String sendPrompt(String prompt) throws Exception {

        String requestBody = "{\n" +
                "  \"model\": \"gpt-3.5-turbo\",\n" +
                "  \"messages\": [\n" +
                "    {\n" +
                "      \"role\": \"user\",\n" +
                "      \"content\": \"" + prompt + "\"\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    public static void main(String[] args) throws Exception {

        String apiKey = "YOUR_API_KEY";
        String endpoint = "https://api.openai.com/v1/chat/completions";

        LLMConnector connector = new LLMConnector(apiKey, endpoint);

        String result = connector.sendPrompt("Explain WSO2 in one sentence");

        System.out.println("AI Response:");
        System.out.println(result);
    }
}
