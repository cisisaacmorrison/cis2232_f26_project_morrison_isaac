package ca.hccis.squash.bo;

import ca.hccis.squash.jpa.entity.PaniniOrder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaniniOrderBO {

    public static void prepareOrder(PaniniOrder order) {

        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }

        boolean custom = "Custom Panini".equals(order.getSandwichName());
        order.setCustomOrder(custom);

        List<String> toppings;
        List<String> sauces;

        if (custom) {
            toppings = order.getSelectedIngredients() == null
                    ? new ArrayList<>()
                    : order.getSelectedIngredients();

            sauces = order.getSelectedSauces() == null
                    ? new ArrayList<>()
                    : order.getSelectedSauces();

        } else {
            toppings = getPresetToppings(order.getSandwichName());
            sauces = getPresetSauces(order.getSandwichName());
        }

        order.setIngredients(String.join(", ", toppings));
        order.setSauce(String.join(", ", sauces));

        order.setOrderTotal(calculateOrderTotal(order, custom, toppings, sauces));
    }

    private static List<String> getPresetToppings(String sandwichName) {

        return switch (sandwichName) {
            case "Classic Italian" ->
                    List.of("Salami", "Pepperoni", "Ham", "Provolone");

            case "Caprese" ->
                    List.of("Tomato", "Mozzarella", "Basil");

            case "Meatball" ->
                    List.of("Meatball", "Tomato", "Mozzarella");

            case "Chicken Pesto" ->
                    List.of("Chicken", "Provolone");

            case "Vegetariano" ->
                    List.of("Tomato", "Peppers", "Mozzarella");

            default -> new ArrayList<>();
        };
    }

    private static List<String> getPresetSauces(String sandwichName) {

        return switch (sandwichName) {
            case "Chicken Pesto", "Vegetariano" ->
                    List.of("Pesto");

            default -> new ArrayList<>();
        };
    }

    private static BigDecimal calculateOrderTotal(
            PaniniOrder order,
            boolean custom,
            List<String> toppings,
            List<String> sauces) {

        BigDecimal total;

        if ("Lunch".equals(order.getSandwichSize())) {
            total = new BigDecimal("10.00");
        } else {
            total = new BigDecimal("15.00");
        }

        if ("Focaccia".equals(order.getBreadType())) {
            total = total.add(new BigDecimal("2.00"));
        }

        if (custom) {
            List<String> allSelections = new ArrayList<>();
            allSelections.addAll(toppings);
            allSelections.addAll(sauces);

            for (int i = 4; i < allSelections.size(); i++) {
                total = total.add(getExtraIngredientPrice(allSelections.get(i)));
            }
        }

        total = total.multiply(new BigDecimal("1.15"));

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal getExtraIngredientPrice(String ingredient) {

        if (List.of(
                "Salami",
                "Pepperoni",
                "Ham",
                "Meatball",
                "Chicken",
                "Mozzarella",
                "Provolone"
        ).contains(ingredient)) {
            return new BigDecimal("2.00");
        }

        return new BigDecimal("1.50");
    }
}
