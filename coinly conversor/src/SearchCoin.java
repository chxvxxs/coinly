import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SearchCoin {
    public String searchCoin(String coinBase){
        String key = System.getenv("API_KEY_CONVERSION");
        URI address = URI.create("https://v6.exchangerate-api.com/v6/" + key + "/latest/" + coinBase);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(address)
                .build();

        try{
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (Exception e) {
            throw new RuntimeException("Error connecting to the API");
        }

    }
}