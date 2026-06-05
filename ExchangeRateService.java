import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExchangeRateService {
    private static final String API_URL = "https://open.er-api.com/v6/latest/";

    public double getExchangeRate(String baseCurrency, String targetCurrency) throws IOException, InterruptedException {
        String urlString = API_URL + baseCurrency.toUpperCase();
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Failed to fetch rates. HTTP Status: " + response.statusCode());
        }

        return parseRateFromJson(response.body(), targetCurrency.toUpperCase());
    }

    private double parseRateFromJson(String json, String targetCurrency) throws IOException {
        String regex = "\"" + targetCurrency + "\"\\s*:\\s*([0-9.]+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        } else {
            throw new IOException("Currency code '" + targetCurrency + "' not found in exchange data.");
        }
    }
}