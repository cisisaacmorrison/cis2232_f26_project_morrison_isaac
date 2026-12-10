package ca.hccis.squash.externalapi.openfoodfacts;

public class OpenFoodFactsTest {

    public static void main(String[] args) {

        OpenFoodFactsService service = new OpenFoodFactsService();

        try {
            OpenFoodFactsSearchResponse results =
                    service.searchByIngredient("mozzarella");

            System.out.println("Products found: " + results.getCount());
            System.out.println();

            if (results.getProducts() != null) {
                for (FoodProduct product : results.getProducts()) {

                    System.out.println("Product: " + product.getProductName());
                    System.out.println("Brand: " + product.getBrands());
                    System.out.println("Barcode: " + product.getCode());
                    System.out.println("Image: " + product.getImageUrl());
                    System.out.println("-----------------------------");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}