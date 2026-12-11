package ca.hccis.panini.bo;

import ca.hccis.panini.jpa.entity.PaniniOrder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Business logic for preparing, validating and calculating panini orders.
 *
 * Handles preset ingredients, custom ingredients, order validation
 * and the calculation of order totals.
 *
 * @author Isaac Morrison
 */
public class PaniniOrderBO {

    /**
     * Prepares a panini order before it is saved.
     *
     * Sets the order date when necessary, determines whether the order
     * is custom, assigns ingredients and sauces, and calculates the total.
     *
     * @param order panini order to prepare
     */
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

        order.setOrderTotal(
                calculateOrderTotal(order, custom, toppings, sauces)
        );
    }

    /**
     * Checks whether an order meets the business rules.
     *
     * Validates the order date, sandwich selection, size, bread,
     * custom toppings and selected sauces.
     *
     * @param order order to validate
     * @return null when valid, or an error message when invalid
     */
    public static String validateOrder(PaniniOrder order) {

        if (order.getOrderDate() != null &&
                order.getOrderDate().isBefore(LocalDate.now())) {
            return "Order date cannot be in the past.";
        }

        if (!List.of("Lunch", "Full").contains(order.getSandwichSize())) {
            return "Please select a valid sandwich size.";
        }

        if (!List.of("Ciabatta", "Focaccia").contains(order.getBreadType())) {
            return "Please select a valid bread type.";
        }

        if (!List.of(
                "Classic Italian",
                "Caprese",
                "Meatball",
                "Chicken Pesto",
                "Vegetariano",
                "Custom Panini"
        ).contains(order.getSandwichName())) {
            return "Please select a valid sandwich.";
        }

        if ("Custom Panini".equals(order.getSandwichName())) {

            List<String> toppings = order.getSelectedIngredients() == null
                    ? new ArrayList<>()
                    : order.getSelectedIngredients();

            List<String> sauces = order.getSelectedSauces() == null
                    ? new ArrayList<>()
                    : order.getSelectedSauces();

            if (toppings.isEmpty()) {
                return "A custom panini must have at least one topping.";
            }

            List<String> validToppings = List.of(
                    "Mozzarella",
                    "Provolone",
                    "Salami",
                    "Pepperoni",
                    "Ham",
                    "Meatball",
                    "Chicken",
                    "Tomato",
                    "Peppers"
            );

            if (!validToppings.containsAll(toppings)) {
                return "One or more selected toppings are invalid.";
            }

            List<String> validSauces = List.of(
                    "Pesto",
                    "Mayo",
                    "Olive Oil",
                    "Balsamic"
            );

            if (!validSauces.containsAll(sauces)) {
                return "One or more selected sauces are invalid.";
            }
        }

        return null;
    }

    /**
     * Returns the preset toppings for a menu sandwich.
     *
     * @param sandwichName name of the selected sandwich
     * @return list of preset toppings
     */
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

    /**
     * Returns the preset sauces for a menu sandwich.
     *
     * @param sandwichName name of the selected sandwich
     * @return list of preset sauces
     */
    private static List<String> getPresetSauces(String sandwichName) {

        return switch (sandwichName) {
            case "Chicken Pesto", "Vegetariano" ->
                    List.of("Pesto");

            default -> new ArrayList<>();
        };
    }

    /**
     * Calculates the total price of an order, including extras and tax.
     *
     * @param order panini order being calculated
     * @param custom whether the order is a custom panini
     * @param toppings selected toppings
     * @param sauces selected sauces
     * @return calculated order total rounded to two decimal places
     */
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
                total = total.add(
                        getExtraIngredientPrice(allSelections.get(i))
                );
            }
        }

        total = total.multiply(new BigDecimal("1.15"));

        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Determines the additional price of an ingredient.
     *
     * @param ingredient ingredient being priced
     * @return additional ingredient price
     */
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
