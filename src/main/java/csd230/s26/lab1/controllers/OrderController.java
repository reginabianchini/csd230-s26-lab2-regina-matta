package csd230.s26.lab1.controllers;

import csd230.s26.lab1.entities.OrderEntity;
import csd230.s26.lab1.repositories.OrderRepository;
import org.hibernate.query.Order;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class OrderController {
    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }
@GetMapping("/orderDetails/{id}")
    public String orderDetails(@PathVariable Long id, Model model) {
    OrderEntity order = orderRepository.findById(id).orElse(null);

    model.addAttribute("order", order);
    return "orderDetails";
    }
    @GetMapping("orderDetails")
    public String latestOrder(Model model){
        OrderEntity order = orderRepository.findAll()
                .stream()
                .reduce((first, second) -> second)
                .orElse(null);

        model.addAttribute("order", order);

        return "orderDetails";
    }
}
