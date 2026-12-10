package ca.hccis.squash.externalapi.openfoodfacts;

import com.google.gson.annotations.SerializedName;

public class FoodProduct {

    private String code;

    @SerializedName("product_name")
    private String productName;

    private String brands;

    @SerializedName("ingredients_text")
    private String ingredients;

    private String allergens;

    @SerializedName("image_url")
    private String imageUrl;

    private Nutriments nutriments;

    public String getCode() {
        return code;
    }

    public String getProductName() {
        return productName;
    }

    public String getBrands() {
        return brands;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getAllergens() {
        return allergens;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Nutriments getNutriments() {
        return nutriments;
    }

    public static class Nutriments {

        @SerializedName("energy-kcal_100g")
        private Double calories;

        @SerializedName("proteins_100g")
        private Double protein;

        @SerializedName("carbohydrates_100g")
        private Double carbohydrates;

        @SerializedName("fat_100g")
        private Double fat;

        public Double getCalories() {
            return calories;
        }

        public Double getProtein() {
            return protein;
        }

        public Double getCarbohydrates() {
            return carbohydrates;
        }

        public Double getFat() {
            return fat;
        }
    }
}