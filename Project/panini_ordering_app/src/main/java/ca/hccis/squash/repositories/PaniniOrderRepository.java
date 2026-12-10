package ca.hccis.squash.repositories;

import ca.hccis.squash.jpa.entity.PaniniOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaniniOrderRepository extends JpaRepository<PaniniOrder, Integer> {

    List<PaniniOrder> findBySandwichNameContainingIgnoreCaseOrIngredientsContainingIgnoreCase(String sandwichName, String ingredients);

}