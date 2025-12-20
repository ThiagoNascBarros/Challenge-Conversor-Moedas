import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gson gson = new Gson().newBuilder().create();
        String coinPrimary, coinSecondary;
        int option = 0;
        final var KEY = "";
            System.out.println("=============== Bem-vindo ao Conversor de Moedas ===============\n" +
                    "1. Dolár para Real Brasileiro\n" +
                    "2. Real Brasileiro para Dolár \n" +
                    "3. Dolár para Peso argentino\n" +
                    "4. Dinheiro Boliviano para Real Brasileiro\n" +
                    "5. Peso chileno para Real Brasileiro\n" +
                    "6. Peso colombiano para Real Brasileiro\n" +
                    "7. Sair\n" +
                    "============================================================\n" +
                    "Digite sua opção: ");

        var URL = "https://v6.exchangerate-api.com/v6/ae894c02ce83c68bafa268bd/pair/BRL/USD";
            option = input.nextInt();
            if (option == 7) {
                System.out.println("\nVolte sempre que quiser converter suas moedas!");
                break;
            }

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonElement elemento = JsonParser.parseString(response.body());
            JsonObject objectRoot = elemento.getAsJsonObject();

            System.out.println();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private static double ConversionRate(JsonObject json) {
        return json.get(EMemberField.CONVERSAO.getValue()).getAsDouble();
    }

}