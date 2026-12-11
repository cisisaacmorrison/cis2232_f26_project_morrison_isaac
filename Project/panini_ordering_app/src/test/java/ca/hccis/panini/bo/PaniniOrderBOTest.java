package ca.hccis.squash.bo;

import ca.hccis.panini.bo.PaniniOrderBO;
import ca.hccis.panini.jpa.entity.PaniniOrder;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PaniniOrderBOTest {

    @Test
    void prepareOrder_chickenPestoCalculatesCorrectTotal() {
        PaniniOrder order = new PaniniOrder();
        order.setSandwichSize("Full");
        order.setBreadType("Ciabatta");
        order.setSandwichName("Chicken Pesto");

        PaniniOrderBO.prepareOrder(order);

        assertEquals("Chicken, Provolone", order.getIngredients());
        assertEquals("Pesto", order.getSauce());
        assertEquals(new BigDecimal("17.25"), order.getOrderTotal());
        assertEquals(false, order.getCustomOrder());
        assertNotNull(order.getOrderDate());
    }

    @Test
    void prepareOrder_customPaniniChargesForExtraIngredients() {
        PaniniOrder order = new PaniniOrder();
        order.setSandwichSize("Lunch");
        order.setBreadType("Focaccia");
        order.setSandwichName("Custom Panini");
        order.setSelectedIngredients(
                List.of("Tomato", "Lettuce", "Peppers", "Onion", "Ham")
        );
        order.setSelectedSauces(List.of());

        PaniniOrderBO.prepareOrder(order);

        assertEquals(
                "Tomato, Lettuce, Peppers, Onion, Ham",
                order.getIngredients()
        );
        assertEquals(new BigDecimal("16.10"), order.getOrderTotal());
        assertEquals(true, order.getCustomOrder());
        assertNotNull(order.getOrderDate());
    }
}
