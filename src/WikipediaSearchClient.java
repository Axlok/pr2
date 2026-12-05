import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class WikipediaSearchClient {
    private static final String API_URL = "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=";
    private final HttpClient httpClient;
    public WikipediaSearchClient() {
        httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
            .build();
    }

    public String Search(String query) throws IOException, InterruptedException{
        String queryCod = URLEncoder.encode(query, StandardCharsets.UTF_8);
        String fullURL = API_URL + queryCod;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fullURL))
                .GET()
                .timeout(Duration.ofSeconds(10))
                .header("da", "das")
                .build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() != 200) {
                throw new IOException("Ошибка");
            }
            return response.body();
        }
        catch (IOException e){
            Thread.currentThread().interrupt();
            throw new IOException("Jib,r", e);
        }
    }
}
