
package ca.hccis.panini.graphql;

import ca.hccis.panini.bo.PaniniOrderBO;
import ca.hccis.panini.jpa.entity.PaniniOrder;
import ca.hccis.panini.repositories.PaniniOrderRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class PaniniOrderGraphQLController {

    private final PaniniOrderRepository repo;

    public PaniniOrderGraphQLController(PaniniOrderRepository repo) {
        this.repo = repo;
    }

    @QueryMapping
    public List<PaniniOrder> orders() {
        List<PaniniOrder> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    @QueryMapping
    public PaniniOrder orderById(@Argument("id") Integer id) {
        Optional<PaniniOrder> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @MutationMapping
    public PaniniOrder createOrder(@Argument("input") PaniniOrderInput input) {
        PaniniOrder entity = input.toEntity();
        PaniniOrderBO.prepareOrder(entity);
        return repo.save(entity);
    }

    @MutationMapping
    public PaniniOrder updateOrder(
            @Argument("id") Integer id,
            @Argument("input") PaniniOrderInput input) {

        if (!repo.existsById(id)) {
            return null;
        }

        PaniniOrder entity = input.toEntity();
        entity.setOrderId(id);
        PaniniOrderBO.prepareOrder(entity);
        return repo.save(entity);
    }

    @MutationMapping
    public Boolean deleteOrder(@Argument("id") Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }

        repo.deleteById(id);
        return true;
    }
}
