package ca.hccis.squash.rest;

import ca.hccis.squash.bo.PaniniOrderBO;
import ca.hccis.squash.jpa.entity.PaniniOrder;
import ca.hccis.squash.repositories.PaniniOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apisecure/v1/orders")
public class SecurePaniniOrderController {

    private final PaniniOrderRepository repo;

    @Autowired
    public SecurePaniniOrderController(PaniniOrderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<List<PaniniOrder>> getAll() {

        List<PaniniOrder> orders = repo.findAll();

        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<PaniniOrder> getById(@PathVariable Integer id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(order -> {
                    repo.delete(order);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<PaniniOrder> create(
            @RequestBody PaniniOrder order) {

        if (order.getSandwichName() == null || order.getSandwichName().isBlank()
                || order.getSandwichSize() == null || order.getSandwichSize().isBlank()
                || order.getBreadType() == null || order.getBreadType().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        if (!List.of("Lunch", "Full").contains(order.getSandwichSize())
                || !List.of("Ciabatta", "Focaccia").contains(order.getBreadType())
                || !List.of("Classic Italian", "Caprese", "Meatball",
                        "Chicken Pesto", "Vegetariano", "Custom Panini")
                .contains(order.getSandwichName())) {
            return ResponseEntity.badRequest().build();
        }

        PaniniOrderBO.prepareOrder(order);
        PaniniOrder saved = repo.save(order);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}