package ca.hccis.squash.externalapi.openfoodfacts;

public class OpenFoodFactsResponse {

    private String code;
    private int status;
    private FoodProduct product;

    public String getCode() {
        return code;
    }

    public int getStatus() {
        return status;
    }

    public FoodProduct getProduct() {
        return product;
    }
}