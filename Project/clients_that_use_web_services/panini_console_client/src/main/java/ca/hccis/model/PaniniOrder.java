package ca.hccis.model;

import java.math.BigDecimal;
import java.util.List;

public class PaniniOrder {

    private Integer orderId;
    private String orderDate;
    private String sandwichSize;
    private String breadType;
    private Boolean customOrder;
    private String sandwichName;
    private String ingredients;
    private String sauce;
    private BigDecimal orderTotal;
    private List<String> selectedIngredients;
    private List<String> selectedSauces;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public String getSandwichSize() {
        return sandwichSize;
    }

    public void setSandwichSize(String sandwichSize) {
        this.sandwichSize = sandwichSize;
    }

    public String getBreadType() {
        return breadType;
    }

    public void setBreadType(String breadType) {
        this.breadType = breadType;
    }

    public Boolean getCustomOrder() {
        return customOrder;
    }

    public void setCustomOrder(Boolean customOrder) {
        this.customOrder = customOrder;
    }

    public String getSandwichName() {
        return sandwichName;
    }

    public void setSandwichName(String sandwichName) {
        this.sandwichName = sandwichName;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getSauce() {
        return sauce;
    }

    public void setSauce(String sauce) {
        this.sauce = sauce;
    }

    public BigDecimal getOrderTotal() {
        return orderTotal;
    }

    public void setOrderTotal(BigDecimal orderTotal) {
        this.orderTotal = orderTotal;
    }

    public List<String> getSelectedIngredients() {
        return selectedIngredients;
    }

    public void setSelectedIngredients(List<String> selectedIngredients) {
        this.selectedIngredients = selectedIngredients;
    }

    public List<String> getSelectedSauces() {
        return selectedSauces;
    }

    public void setSelectedSauces(List<String> selectedSauces) {
        this.selectedSauces = selectedSauces;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                "\nOrder Date: " + orderDate +
                "\nSandwich: " + sandwichName +
                "\nSize: " + sandwichSize +
                "\nBread: " + breadType +
                "\nCustom Order: " + customOrder +
                "\nIngredients: " + ingredients +
                "\nSauce: " + sauce +
                "\nTotal: $" + orderTotal +
                "\n----------------------------";
    }
}