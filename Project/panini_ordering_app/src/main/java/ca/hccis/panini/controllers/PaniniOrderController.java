package ca.hccis.squash.controllers;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import ca.hccis.squash.bo.PaniniOrderBO;
import ca.hccis.squash.jpa.entity.PaniniOrder;
import ca.hccis.squash.repositories.PaniniOrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Controller responsible for managing panini orders.
 *
 * Provides functionality to list, search, add, edit and delete
 * customer panini orders.
 *
 * @author Isaac Morrison
 * @since 2026-12-09
 */
@Controller
public class PaniniOrderController {

    private final PaniniOrderRepository paniniOrderRepository;

    /**
     * Creates the controller and injects the panini order repository.
     *
     * @param paniniOrderRepository repository used to access panini orders
     */
    public PaniniOrderController(PaniniOrderRepository paniniOrderRepository) {
        this.paniniOrderRepository = paniniOrderRepository;
    }

    /**
     * Displays all panini orders or searches by sandwich name and ingredients.
     *
     * @param search optional search text
     * @param model model used to pass order information to the view
     * @return the panini order list page
     */
    @GetMapping("/panini-orders")
    public String listOrders(
            @RequestParam(required = false) String search,
            Model model) {

        List<PaniniOrder> orders;

        if (search != null && !search.isBlank()) {
            orders = paniniOrderRepository
                    .findBySandwichNameContainingIgnoreCaseOrIngredientsContainingIgnoreCase(
                            search, search);
        } else {
            orders = paniniOrderRepository.findAll();
        }

        model.addAttribute("orders", orders);
        model.addAttribute("search", search);

        return "panini/list";
    }

    /**
     * Displays the form for creating a new panini order.
     *
     * @param model model used to pass a new order to the view
     * @return the panini order form
     */
    @GetMapping("/panini-orders/add")
    public String showAddOrderForm(Model model) {

        model.addAttribute("order", new PaniniOrder());
        model.addAttribute("isEdit", false);

        return "panini/add";
    }

    /**
     * Validates and saves a new panini order.
     *
     * @param order panini order submitted by the user
     * @param model model used to display validation errors
     * @return the order form if invalid, otherwise the order list
     */
    @PostMapping("/panini-orders/add")
    public String addOrder(
            @Valid @ModelAttribute("order") PaniniOrder order,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "panini/add";
        }

        String validationError = PaniniOrderBO.validateOrder(order);

        if (validationError != null) {
            model.addAttribute("errorMessage", validationError);
            model.addAttribute("isEdit", false);
            return "panini/add";
        }

        saveOrder(order);

        return "redirect:/panini-orders";
    }

    /**
     * Retrieves an existing order and displays its information for editing.
     *
     * @param id unique identifier of the order
     * @param model model used to pass the order to the view
     * @return the edit form or the order list if the order does not exist
     */
    @GetMapping("/panini-orders/edit/{id}")
    public String showEditOrderForm(
            @PathVariable Integer id,
            Model model) {

        PaniniOrder order = paniniOrderRepository.findById(id).orElse(null);

        if (order == null) {
            return "redirect:/panini-orders";
        }

        if (order.getIngredients() != null && !order.getIngredients().isBlank()) {
            order.setSelectedIngredients(
                    new ArrayList<>(Arrays.asList(
                            order.getIngredients().split(",\\s*")))
            );
        } else {
            order.setSelectedIngredients(new ArrayList<>());
        }

        if (order.getSauce() != null && !order.getSauce().isBlank()) {
            order.setSelectedSauces(
                    new ArrayList<>(Arrays.asList(
                            order.getSauce().split(",\\s*")))
            );
        } else {
            order.setSelectedSauces(new ArrayList<>());
        }

        model.addAttribute("order", order);
        model.addAttribute("isEdit", true);

        return "panini/add";
    }

    /**
     * Validates and updates an existing panini order.
     *
     * @param id unique identifier of the order being updated
     * @param order updated order information submitted by the user
     * @param model model used to display validation errors
     * @return the edit form if invalid, otherwise the order list
     */
    @PostMapping("/panini-orders/edit/{id}")
    public String updateOrder(
            @PathVariable Integer id,
            @Valid @ModelAttribute("order") PaniniOrder order,
            BindingResult bindingResult,
            Model model) {

        PaniniOrder existingOrder = paniniOrderRepository.findById(id).orElse(null);

        if (existingOrder == null) {
            return "redirect:/panini-orders";
        }

        if (bindingResult.hasErrors()) {
            order.setOrderId(id);
            model.addAttribute("isEdit", true);
            return "panini/add";
        }

        String validationError = PaniniOrderBO.validateOrder(order);

        if (validationError != null) {
            order.setOrderId(id);
            model.addAttribute("errorMessage", validationError);
            model.addAttribute("isEdit", true);
            return "panini/add";
        }

        existingOrder.setOrderDate(order.getOrderDate());
        existingOrder.setSandwichName(order.getSandwichName());
        existingOrder.setSandwichSize(order.getSandwichSize());
        existingOrder.setBreadType(order.getBreadType());
        existingOrder.setSelectedIngredients(order.getSelectedIngredients());
        existingOrder.setSelectedSauces(order.getSelectedSauces());

        saveOrder(existingOrder);

        return "redirect:/panini-orders";
    }


    /**
     * Deletes an existing panini order.
     *
     * @param id unique identifier of the order being deleted
     * @return redirect to the order list
     */
    @PostMapping("/panini-orders/delete/{id}")
    public String deleteOrder(@PathVariable Integer id) {

        paniniOrderRepository.deleteById(id);

        return "redirect:/panini-orders";
    }

    /**
     * Prepares an order and saves it to the database.
     *
     * @param order panini order to prepare and save
     */
    private void saveOrder(PaniniOrder order) {

        PaniniOrderBO.prepareOrder(order);
        paniniOrderRepository.save(order);
    }
}
