package ca.hccis.panini.rest;

import ca.hccis.panini.jpa.entity.PaniniOrder;
import ca.hccis.panini.repositories.PaniniOrderRepository;
import ca.hccis.panini.rest.PaniniOrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaniniOrderServiceTest {

    @Mock
    private PaniniOrderRepository repo;

    @InjectMocks
    private PaniniOrderService service;

    @Test
    void create_validOrderReturnsCreated() {
        PaniniOrder order = new PaniniOrder();
        order.setSandwichName("Chicken Pesto");
        order.setSandwichSize("Full");
        order.setBreadType("Ciabatta");

        when(repo.save(any(PaniniOrder.class))).thenAnswer(invocation -> {
            PaniniOrder saved = invocation.getArgument(0);
            saved.setOrderId(1);
            return saved;
        });

        ResponseEntity<PaniniOrder> response = service.create(order);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getOrderId());
        assertEquals("Chicken Pesto", response.getBody().getSandwichName());
        assertEquals("17.25", response.getBody().getOrderTotal().toString());

        verify(repo).save(any(PaniniOrder.class));
    }

    @Test
    void create_invalidOrderReturnsBadRequest() {
        PaniniOrder order = new PaniniOrder();
        order.setSandwichName("Chicken Pesto");
        order.setSandwichSize("Small");
        order.setBreadType("Ciabatta");

        ResponseEntity<PaniniOrder> response = service.create(order);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());

        verify(repo, never()).save(any(PaniniOrder.class));
    }
}
