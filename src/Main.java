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
        String coinPrimary, coinSecondary;
        int option = 0;
        final var KEY = "";

        while (true) {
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

            option = input.nextInt();
            if (option == 7) {
                System.out.println("\nVolte sempre que quiser converter suas moedas!");
                break;
            }

            String[] coins = SelectCoinsConvert(option);

            coinPrimary = coins[0];
            coinSecondary = coins[1];

            System.out.println("Digite o valor que você quer converter de " + coinPrimary.trim() + " para " + coinSecondary.trim() + ": ");
            var valueForConvert = input.nextDouble();

            var URL = "https://v6.exchangerate-api.com/v6/" + KEY + "/pair/" + coinPrimary + "/" + coinSecondary;

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .GET()
                    .build();

            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                JsonElement element = JsonParser.parseString(response.body());
                JsonObject json = element.getAsJsonObject();
                var conversion = ConversionRate(json, valueForConvert);

                System.out.printf("\nValor convertido: %.2f\n\n", conversion);
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
    }

    // Receives JSON to retrieve the "conversion_rate" field
    private static double ConversionRate(JsonObject json, double value) {
        double valueNotConvert = json.get(EMemberField.CONVERSAO.getValue()).getAsDouble();
        return value * valueNotConvert;
    }

    private static String[] SelectCoinsConvert(int numberSelect) {
        return switch (numberSelect) {
            case 1 -> new String[]{"USD", "BRL"};
            case 2 -> new String[]{"BRL", "USD"};
            case 3 -> new String[]{"USD", "ARS"};
            case 4 -> new String[]{"BOB", "BRL"};
            case 5 -> new String[]{"CLP", "BRL"};
            case 6 -> new String[]{"COP", "BRL"};
            default -> new String[]{};
        };
    }

}