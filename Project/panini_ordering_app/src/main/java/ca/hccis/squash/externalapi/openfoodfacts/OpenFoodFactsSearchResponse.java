package ca.hccis.squash.externalapi.openfoodfacts;

import java.util.List;

public class OpenFoodFactsSearchResponse {

    private int count;
    private List<FoodProduct> products;

    public int getCount() {
        return count;
    }

    public List<FoodProduct> getProducts() {
        return products;
    }
}
