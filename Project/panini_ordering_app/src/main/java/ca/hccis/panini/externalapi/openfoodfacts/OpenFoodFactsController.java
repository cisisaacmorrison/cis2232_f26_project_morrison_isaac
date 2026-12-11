package ca.hccis.panini.externalapi.openfoodfacts;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.List;

@Controller
public class OpenFoodFactsController {

    private final OpenFoodFactsService openFoodFactsService;

    public OpenFoodFactsController(OpenFoodFactsService openFoodFactsService) {
        this.openFoodFactsService = openFoodFactsService;
    }

    @GetMapping("/ingredients")
    public String searchIngredients(
            @RequestParam(required = false) String ingredient,
            Model model) {

        model.addAttribute("ingredient", ingredient);

        if (ingredient != null && !ingredient.isBlank()) {
            try {
                OpenFoodFactsSearchResponse results =
                        openFoodFactsService.searchByIngredient(ingredient);

                if (results.getProducts() != null) {
                    model.addAttribute("results", results.getProducts());
                    model.addAttribute(
                            "productCount",
                            results.getProducts().size()
                    );
                } else {
                    model.addAttribute("results", List.of());
                    model.addAttribute("productCount", 0);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                model.addAttribute(
                        "error",
                        "The product search was interrupted."
                );

            } catch (IOException e) {
                model.addAttribute(
                        "error",
                        "Unable to retrieve products from Open Food Facts. Please try again later."
                );
            }
        }

        return "externalapi/openfoodfacts/search";
    }

    @GetMapping("/ingredients/product/{barcode}")
    public String viewProduct(
            @PathVariable String barcode,
            Model model) {

        try {
            FoodProduct product =
                    openFoodFactsService.getProductByBarcode(barcode);

            if (product == null) {
                model.addAttribute(
                        "error",
                        "Product information could not be found."
                );
            } else {
                model.addAttribute("product", product);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            model.addAttribute(
                    "error",
                    "The product lookup was interrupted."
            );

        } catch (IOException e) {
            model.addAttribute(
                    "error",
                    "Unable to retrieve product information. Please try again later."
            );
        }

        return "externalapi/openfoodfacts/product";
    }
}