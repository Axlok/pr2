import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class Main {

    static class WikipediaSearchClient {
        private static final String API_URL =
                "https://ru.wikipedia.org/w/api.php?action=query&list=search&utf8=&format=json&srsearch=";
        private final HttpClient httpClient;

        public WikipediaSearchClient() {
            this.httpClient = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();
        }

        public void search(String query) throws IOException, InterruptedException {
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
            String fullUrl = API_URL + encodedQuery;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(fullUrl))
                    .GET()
                    .timeout(Duration.ofSeconds(10))
                    .header("User-Agent", "JavaWikiClient/1.0 (student@example.com)")
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new IOException("Ошибка HTTP: " + response.statusCode());
            }

            System.out.println(response.body());
        }
    }

    public static void main(String[] args) {
        WikipediaSearchClient client = new WikipediaSearchClient();
        try {
            client.search("ЛЭТИ");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}