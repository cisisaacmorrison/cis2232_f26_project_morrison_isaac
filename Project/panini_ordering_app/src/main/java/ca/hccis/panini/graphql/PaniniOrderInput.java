package ca.hccis.panini.graphql;

import ca.hccis.panini.jpa.entity.PaniniOrder;
import java.util.List;

public class PaniniOrderInput {

    private String sandwichSize;
    private String breadType;
    private String sandwichName;
    private List<String> selectedIngredients;
    private List<String> selectedSauces;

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

    public String getSandwichName() {
        return sandwichName;
    }

    public void setSandwichName(String sandwichName) {
        this.sandwichName = sandwichName;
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

    public PaniniOrder toEntity() {
        PaniniOrder order = new PaniniOrder();

        order.setSandwichSize(this.sandwichSize);
        order.setBreadType(this.breadType);
        order.setSandwichName(this.sandwichName);
        order.setSelectedIngredients(this.selectedIngredients);
        order.setSelectedSauces(this.selectedSauces);

        return order;
    }
}