import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TranslatorService {

    public static String translate(String text, String from, String to) {

        try {

            String json = "{\"from\":\"" + from +
                          "\",\"to\":\"" + to +
                          "\",\"text\":\"" + text + "\"}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://google-translate113.p.rapidapi.com/api/v1/translator/text"))
                    .header("x-rapidapi-key", "c72efae901msh7f6073286f0fe7bp12fd9cjsn574318b68d0a")
                    .header("x-rapidapi-host", "google-translate113.p.rapidapi.com")
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient().send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            String result = response.body();

int start = result.indexOf("\"trans\":\"") + 9;
int end = result.indexOf("\"", start);
System.out.println(result);
return result.substring(start, end);

        } catch (Exception e) {
            return e.getMessage();
        }
    }
}