package ca.hccis.main;

import ca.hccis.model.PaniniOrder;
import ca.hccis.util.CisUtility;
import ca.hccis.util.UtilityRest;

import java.util.List;

public class Controller {

    public static void main(String[] args) {

        String choice = "";

        while (!choice.equalsIgnoreCase("X")) {

            System.out.println("\n===== PANINI ORDER MANAGEMENT =====");
            System.out.println("A - Add Order");
            System.out.println("V - View All Orders");
            System.out.println("S - Search Order by ID");
            System.out.println("D - Delete Order");
            System.out.println("X - Exit");

            choice = CisUtility.getInputString("Enter choice: ");

            switch (choice.toUpperCase()) {

                case "A":
                    addOrder();
                    break;

                case "V":
                    viewOrders();
                    break;

                case "S":
                    searchOrder();
                    break;

                case "D":
                    deleteOrder();
                    break;

                case "X":
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addOrder() {

        System.out.println("\n===== ADD PANINI ORDER =====");

        PaniniOrder order = new PaniniOrder();

        System.out.println("Available sandwiches:");
        System.out.println("1 - Classic Italian");
        System.out.println("2 - Caprese");
        System.out.println("3 - Meatball");
        System.out.println("4 - Chicken Pesto");
        System.out.println("5 - Vegetariano");
        System.out.println("6 - Custom Panini");

        int sandwichChoice = CisUtility.getInputInt("Choose sandwich: ");

        String[] sandwiches = {
                "Classic Italian",
                "Caprese",
                "Meatball",
                "Chicken Pesto",
                "Vegetariano",
                "Custom Panini"
        };

        if (sandwichChoice < 1 || sandwichChoice > sandwiches.length) {
            System.out.println("Invalid sandwich choice.");
            return;
        }

        order.setSandwichName(sandwiches[sandwichChoice - 1]);

        System.out.println("\nAvailable sizes:");
        System.out.println("1 - Lunch ($10)");
        System.out.println("2 - Full ($15)");

        int sizeChoice = CisUtility.getInputInt("Choose size: ");

        if (sizeChoice == 1) {
            order.setSandwichSize("Lunch");
        } else if (sizeChoice == 2) {
            order.setSandwichSize("Full");
        } else {
            System.out.println("Invalid size choice.");
            return;
        }

        System.out.println("\nAvailable breads:");
        System.out.println("1 - Ciabatta");
        System.out.println("2 - Focaccia (+$2)");

        int breadChoice = CisUtility.getInputInt("Choose bread: ");

        if (breadChoice == 1) {
            order.setBreadType("Ciabatta");
        } else if (breadChoice == 2) {
            order.setBreadType("Focaccia");
        } else {
            System.out.println("Invalid bread choice.");
            return;
        }

        if (order.getSandwichName().equals("Custom Panini")) {

            System.out.println("\nEnter your custom ingredients.");
            System.out.println("Separate ingredients with commas.");
            String ingredients = CisUtility.getInputString("Ingredients: ");

            order.setSelectedIngredients(
                    List.of(ingredients.split("\\s*,\\s*"))
            );

            String sauces = CisUtility.getInputString(
                    "Sauces (separate with commas, or leave blank): "
            );

            if (!sauces.isBlank()) {
                order.setSelectedSauces(
                        List.of(sauces.split("\\s*,\\s*"))
                );
            } else {
                order.setSelectedSauces(List.of());
            }
        }

        System.out.println("\nSubmitting order...");

        PaniniOrder savedOrder = UtilityRest.addOrder(order);

        if (savedOrder != null) {
            System.out.println("\nOrder successfully created!");
            System.out.println(savedOrder);
        }
    }

    private static void viewOrders() {

        System.out.println("\n===== ALL PANINI ORDERS =====");

        List<PaniniOrder> orders = UtilityRest.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders to display.");
            return;
        }

        for (PaniniOrder order : orders) {
            System.out.println(order);
        }
    }

    private static void searchOrder() {

        System.out.println("\n===== SEARCH PANINI ORDER =====");

        int id = CisUtility.getInputInt("Enter order ID: ");

        PaniniOrder order = UtilityRest.getOrderById(id);

        if (order != null) {
            System.out.println(order);
        }
    }

    private static void deleteOrder() {

        System.out.println("\n===== DELETE PANINI ORDER =====");

        int id = CisUtility.getInputInt("Enter order ID: ");

        String confirmation = CisUtility.getInputString(
                "Are you sure you want to delete this order? (Y/N): "
        );

        if (confirmation.equalsIgnoreCase("Y")) {

            boolean deleted = UtilityRest.deleteOrder(id);

            if (deleted) {
                System.out.println("Order successfully deleted.");
            }

        } else {
            System.out.println("Deletion cancelled.");
        }
    }
}