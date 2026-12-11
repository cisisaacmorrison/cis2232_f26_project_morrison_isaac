package ca.hccis.util;

import ca.hccis.model.PaniniOrder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class UtilityRest {

    private static final String BASE_URL =
            "http://localhost:8080/api/PaniniService/v1/orders";

    private static final Gson gson = new Gson();

    public static List<PaniniOrder> getAllOrders() {

        List<PaniniOrder> orders = new ArrayList<>();

        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();

            if (responseCode == 204) {
                System.out.println("No orders found.");
            } else if (responseCode == 200) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                Type listType = new TypeToken<List<PaniniOrder>>() {}.getType();

                orders = gson.fromJson(reader, listType);

                reader.close();
            } else {
                System.out.println("Error retrieving orders. Code: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Error connecting to the server: " + e.getMessage());
        }

        return orders;
    }

    public static PaniniOrder getOrderById(int id) {

        try {
            URL url = new URL(BASE_URL + "/" + id);
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();

            if (responseCode == 200) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                PaniniOrder order = gson.fromJson(reader, PaniniOrder.class);

                reader.close();
                connection.disconnect();

                return order;
            } else if (responseCode == 404) {
                System.out.println("Order not found.");
            } else {
                System.out.println("Error retrieving order. Code: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Error connecting to the server: " + e.getMessage());
        }

        return null;
    }

    public static PaniniOrder addOrder(PaniniOrder order) {

        try {
            URL url = new URL(BASE_URL);
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);

            String json = gson.toJson(order);

            connection.getOutputStream().write(json.getBytes("UTF-8"));

            int responseCode = connection.getResponseCode();

            if (responseCode == 201) {

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                PaniniOrder savedOrder = gson.fromJson(reader, PaniniOrder.class);

                reader.close();
                connection.disconnect();

                return savedOrder;

            } else if (responseCode == 400) {
                System.out.println("Invalid order. Please check the information.");
            } else {
                System.out.println("Error creating order. Code: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Error connecting to the server: " + e.getMessage());
        }

        return null;
    }

    public static boolean deleteOrder(int id) {

        try {
            URL url = new URL(BASE_URL + "/" + id);
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("DELETE");

            int responseCode = connection.getResponseCode();

            if (responseCode == 204) {
                connection.disconnect();
                return true;
            } else if (responseCode == 404) {
                System.out.println("Order not found.");
            } else {
                System.out.println("Error deleting order. Code: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            System.out.println("Error connecting to the server: " + e.getMessage());
        }

        return false;
    }
}