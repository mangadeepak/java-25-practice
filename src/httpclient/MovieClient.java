package httpclient;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import httpclient.domain.Movie;

public class MovieClient {

    private HttpClient client = HttpClient.newBuilder()
                            .connectTimeout(Duration.ofSeconds(2))
                            .build();

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule()).configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);                       

    public static String ALL_MOVIES_URL = "http://127.0.0.1:8000/src/httpclient/resources/movies.json";
    public static String MOVIE_BY_ID_URL = "http://127.0.0.1:8000/src/httpclient/resources/movie_by_id.json";

    public Movie getMovieById() throws IOException, InterruptedException {
        IO.println("========= Executing getMovieById() ==================");
        var request = requestBuilder(MOVIE_BY_ID_URL);
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        IO.println("Status code as : " + response.statusCode());
        return objectMapper.readValue(response.body(), Movie.class);
    }

    public List<Movie> getAllMovies() throws IOException, InterruptedException{
        IO.println("========= Executing getAllMovies() ==================");
        var request = requestBuilder(ALL_MOVIES_URL);
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());
        IO.println("Status code as : " + response.statusCode());
        return objectMapper.readValue(response.body(), new TypeReference<>() {
            });
    }

    public CompletableFuture<Movie> getMovieByIdAsync() {
        IO.println("========= Executing getMovieByIdAsync() ==================");
        var request = requestBuilder(MOVIE_BY_ID_URL);
        var response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
        return response
            .thenApply(httpResponse -> {
                IO.println("Status code is : " + httpResponse.statusCode());
                 try {
                    return objectMapper.readValue(httpResponse.body(), Movie.class);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
    }

    public CompletableFuture<List<Movie>> getAllMoviesAsync() {
        IO.println("========= Executing getAllMoviesAsync() ==================");
        var request = requestBuilder(ALL_MOVIES_URL);
        var response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
        return response
            .thenApply(httpResponse -> {
                IO.println("Status code is : " + httpResponse.statusCode());
                 try {
                    return objectMapper.readValue(httpResponse.body(), new TypeReference<List<Movie>>() {
                        
                    });
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
    }

    public static HttpRequest requestBuilder(String url) {
        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
    }
}
