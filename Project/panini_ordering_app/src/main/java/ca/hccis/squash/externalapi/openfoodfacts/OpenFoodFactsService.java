package ca.hccis.squash.externalapi.openfoodfacts;

import com.google.gson.Gson;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class OpenFoodFactsService {

    private static final String API_URL =
            "https://world.openfoodfacts.org/api/v2/product/";

    private static final String SEARCH_URL =
            "https://world.openfoodfacts.org/api/v2/search";

    private final HttpClient httpClient;
    private final Gson gson;

    public OpenFoodFactsService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public FoodProduct getProductByBarcode(String barcode)
            throws IOException, InterruptedException {

        String url = API_URL + barcode + ".json";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "AldoRenysPaniniApp/1.0")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Open Food Facts returned status: "
                            + response.statusCode()
            );
        }

        OpenFoodFactsResponse apiResponse =
                gson.fromJson(
                        response.body(),
                        OpenFoodFactsResponse.class
                );

        if (apiResponse.getStatus() != 1
                || apiResponse.getProduct() == null) {
            return null;
        }

        return apiResponse.getProduct();
    }

    public OpenFoodFactsSearchResponse searchByIngredient(String ingredient)
            throws IOException, InterruptedException {

        String encodedIngredient = URLEncoder.encode(
                ingredient.trim().toLowerCase().replace(" ", "-"),
                StandardCharsets.UTF_8
        );

        String url = SEARCH_URL
                + "?ingredients_tags_en=" + encodedIngredient
                + "&page_size=20"
                + "&fields=code,product_name,brands,ingredients_text,image_url";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("User-Agent", "AldoRenysPaniniApp/1.0")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new IOException(
                    "Open Food Facts returned status: "
                            + response.statusCode()
            );
        }

        return gson.fromJson(
                response.body(),
                OpenFoodFactsSearchResponse.class
        );
    }
}
